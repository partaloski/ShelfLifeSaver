package com.partaloski.auth.handler;

import com.partaloski.auth.model.auth.TokenAuthContext;
import com.partaloski.common.model.aws.AuthPolicy;
import com.partaloski.common.service.AuthService;
import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets={FunctionError.class})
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
