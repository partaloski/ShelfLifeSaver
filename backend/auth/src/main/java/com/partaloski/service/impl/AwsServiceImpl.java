package com.partaloski.service.impl;

import com.partaloski.service.AwsService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.ssm.SsmClient;
import software.amazon.awssdk.services.ssm.SsmClientBuilder;

import static com.partaloski.utils.helper.AwsSecretsHelper.generateGetParameterRequest;
import static com.partaloski.utils.helper.AwsSecretsHelper.generateSecretValueRequest;

@ApplicationScoped
public class AwsServiceImpl implements AwsService {
    private final SsmClient ssmClient;
    private final SecretsManagerClient secretsManagerClient;

    @Inject
    Region awsRegion;

    public AwsServiceImpl(AwsCredentials awsCredentials) {
        this.ssmClient = SsmClient
                .builder()
                .credentialsProvider(() -> awsCredentials)
                .region(awsRegion)
                .build();

        this.secretsManagerClient = SecretsManagerClient
                .builder()
                .credentialsProvider(() -> awsCredentials)
                .region(awsRegion)
                .build();
    }

    @Override
    public String ssmGetSecretValue(String field) {
        var parameterRequest = generateGetParameterRequest(field);

        var ssmParameter = ssmClient.getParameter(parameterRequest);

        return ssmParameter.parameter().value();
    }

    @Override
    public String secretsManagerGetSecretValue(String field) {
        var secretValueRequest = generateSecretValueRequest(field);

        var secret = secretsManagerClient.getSecretValue(secretValueRequest);

        return secret.secretString();
    }
}
