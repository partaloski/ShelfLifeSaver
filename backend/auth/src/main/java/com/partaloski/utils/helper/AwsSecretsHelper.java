package com.partaloski.utils.helper;

import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;

import static com.partaloski.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class AwsSecretsHelper {
    private AwsSecretsHelper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }
    public static GetSecretValueRequest generateSecretValueRequest(String name) {
        return GetSecretValueRequest
                .builder()
                .secretId(name)
                .build();
    }
}
