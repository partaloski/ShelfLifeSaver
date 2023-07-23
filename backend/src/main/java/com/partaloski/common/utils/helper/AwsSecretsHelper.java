package com.partaloski.common.utils.helper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

import static java.lang.Boolean.TRUE;

import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.ssm.model.GetParameterRequest;

public class AwsSecretsHelper {
    private AwsSecretsHelper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static GetSecretValueRequest generateSecretValueRequest(String name) {
        return GetSecretValueRequest.builder().secretId(name).build();
    }

    public static GetParameterRequest generateGetParameterRequest(String name) {
        return GetParameterRequest.builder().name(name).withDecryption(TRUE).build();
    }
}
