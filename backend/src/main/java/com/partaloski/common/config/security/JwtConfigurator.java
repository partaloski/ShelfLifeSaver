package com.partaloski.common.config.security;

import com.partaloski.common.model.security.JwtAlgorithms;
import com.partaloski.common.model.security.JwtVerifiers;
import com.partaloski.common.service.AwsService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;

import static com.partaloski.common.utils.common.ExceptionStringsContainer.RUNTIME_JWT_ALGORITHMS_FAILED_CREATION;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.RUNTIME_JWT_VERIFIERS_FAILED_CREATION;
import static com.partaloski.common.utils.common.ParameterConstants.SM_ACCESS_TOKEN_SECRET_PARAM;
import static com.partaloski.common.utils.common.ParameterConstants.SM_REFRESH_TOKEN_SECRET_PARAM;

@ApplicationScoped
public class JwtConfigurator {
    @Inject
    AwsService awsService;

    @Produces
    public JwtAlgorithms getJwtAlgorithms() {
        try {
            String accessTokenAlgorithmSecret =
                    awsService.secretsManagerGetSecretValue(SM_ACCESS_TOKEN_SECRET_PARAM);
            String refreshTokenAlgorithmSecret =
                    awsService.secretsManagerGetSecretValue(SM_REFRESH_TOKEN_SECRET_PARAM);

            return new JwtAlgorithms(accessTokenAlgorithmSecret, refreshTokenAlgorithmSecret);
        } catch (Exception e) {
            throw new RuntimeException(RUNTIME_JWT_ALGORITHMS_FAILED_CREATION, e);
        }
    }

    @Produces
    public JwtVerifiers getJwtVerifiers() {
        try {
            JwtAlgorithms jwtAlgorithms = getJwtAlgorithms();

            return new JwtVerifiers(jwtAlgorithms);
        } catch (Exception e) {
            throw new RuntimeException(RUNTIME_JWT_VERIFIERS_FAILED_CREATION, e);
        }
    }
}
