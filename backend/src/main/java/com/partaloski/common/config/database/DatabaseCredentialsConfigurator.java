package com.partaloski.common.config.database;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.model.common.DatabaseInstance;
import com.partaloski.common.service.AwsService;
import io.quarkus.arc.Unremovable;
import io.quarkus.credentials.CredentialsProvider;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.HashMap;
import java.util.Map;

import static com.partaloski.common.utils.common.DatabaseConstants.*;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.RUNTIME_DATABASE_CONFIG_FAILED_CREATION;

@ApplicationScoped
@Unremovable
public class DatabaseCredentialsConfigurator implements CredentialsProvider {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    @Inject
    AwsService awsService;

    @Override
    public Map<String, String> getCredentials(String credentialsProviderName) {
        Map<String, String> credentialsMap = new HashMap<>();
        DatabaseInstance dbInstance;

        try {
            dbInstance = getDbInstanceConfig();
        } catch (JsonProcessingException e) {
            throw new RuntimeException(RUNTIME_DATABASE_CONFIG_FAILED_CREATION, e);
        }

        credentialsMap.put(USER_PROPERTY_NAME, dbInstance.jdbcUsername());
        credentialsMap.put(PASSWORD_PROPERTY_NAME, dbInstance.jdbcPassword());

        return credentialsMap;
    }

    DatabaseInstance getDbInstanceConfig() throws JsonProcessingException {
        var databaseCredentials = awsService.secretsManagerGetSecretValue(DB_CREDENTIALS_PARAM);

        Map<String, String> credentialsValues = objectMapper.readValue(databaseCredentials, new TypeReference<>() {});

        return new DatabaseInstance(
                credentialsValues.get(USERNAME_PARAM),
                credentialsValues.get(PASSWORD_PARAM));
    }
}
