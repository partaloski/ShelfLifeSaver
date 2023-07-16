package com.partaloski.common.config.aws;

import software.amazon.awssdk.auth.credentials.AwsCredentials;

public record CustomAwsCredentials(String accessKeyId, String secretAccessKey) implements AwsCredentials {
}
