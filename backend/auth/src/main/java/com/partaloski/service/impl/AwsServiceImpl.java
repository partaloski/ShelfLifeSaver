package com.partaloski.service.impl;

import com.partaloski.service.AwsService;
import jakarta.enterprise.context.ApplicationScoped;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import static com.partaloski.utils.helper.AwsSecretsHelper.generateSecretValueRequest;

@ApplicationScoped
public class AwsServiceImpl implements AwsService {
    private final SecretsManagerClient secretsManagerClient;

    public AwsServiceImpl(AwsCredentials awsCredentials) {
        this.secretsManagerClient = SecretsManagerClient
                .builder()
                .credentialsProvider(() -> awsCredentials)
                .region(Region.US_WEST_2)
                .build();
    }

    @Override
    public String secretsManagerGetSecretValue(String field) {
        var secretValueRequest = generateSecretValueRequest(field);

        var secret = secretsManagerClient.getSecretValue(secretValueRequest);

        return secret.secretString();
    }
}
