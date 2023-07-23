package com.partaloski.common.config.aws;

import static com.partaloski.common.utils.common.Constants.*;

import static java.util.Objects.isNull;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;
import jakarta.enterprise.inject.Produces;

import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials;
import software.amazon.awssdk.regions.Region;

@ApplicationScoped
public class AwsCredentialsConfigurator {
    @Produces
    @Default
    public AwsCredentials getAwsCredentials() {
        String accessKeySecret = System.getenv(AWS_SECRET_ACCESS_KEY);
        String accessKeyId = System.getenv(AWS_ACCESS_KEY_ID);
        String sessionKey = System.getenv(AWS_SESSION_TOKEN);

        if (isNull(sessionKey) || sessionKey.isBlank()) {
            return new CustomAwsCredentials(accessKeyId, accessKeySecret);
        } else {
            return AwsSessionCredentials.create(accessKeyId, accessKeySecret, sessionKey);
        }
    }

    @Produces
    @Default
    public Region getRegion() {
        String region =
                !isNull(System.getenv(AWS_REGION))
                        ? System.getenv(AWS_REGION)
                        : System.getenv(AWS_DEFAULT_REGION);

        if (isNull(region)) {
            return Region.EU_CENTRAL_1;
        }

        return Region.of(region);
    }
}
