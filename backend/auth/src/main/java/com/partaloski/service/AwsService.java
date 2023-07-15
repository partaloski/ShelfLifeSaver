package com.partaloski.service;

public interface AwsService {
    String ssmGetSecretValue(String field);
    String secretsManagerGetSecretValue(String field);
}
