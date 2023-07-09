package com.partaloski.handler;

import com.partaloski.model.auth.TokenAuthContext;
import com.partaloski.model.aws.AuthPolicy;
import com.partaloski.service.AuthService;
import io.quarkus.funqy.Funq;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiAuthorizerFunction {
    private static final Logger logger = LoggerFactory.getLogger(ApiAuthorizerFunction.class);
    @Inject
    AuthService authService;

    @Funq("apiAuthorizerFunction")
    public AuthPolicy authorizeApi(TokenAuthContext context) {
        try{
            logger.info("Validating token for methodArn {{}}", context.methodArn());

            var authPolicy = authService.authorize(context);

            logger.info("Validated token successfully!");

            return authPolicy;
        }
        catch (Exception e){
            logger.error("Token FAILED to be validated!!!");
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
