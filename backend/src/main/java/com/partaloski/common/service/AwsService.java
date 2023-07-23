package com.partaloski.common.service;

public interface AwsService {
    String ssmGetSecretValue(String field);

    String secretsManagerGetSecretValue(String field);
}
