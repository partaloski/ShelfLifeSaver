package com.partaloski.common.utils.common;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class LoggerStringsContainer {
    private LoggerStringsContainer() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    // JwtService
    public static final String JWT_SERVICE_TOKEN_VALIDATION_STARTED =
            "Inside validateToken (access token) method.";
    public static final String JWT_SERVICE_TOKEN_VALIDATION_FINISHED =
            "Token validated SUCCESSFULLY.";
    public static final String JWT_SERVICE_TOKEN_VALIDATION_FAILED =
            "Token [{}] FAILED to be validated.";
    public static final String JWT_SERVICE_REFRESH_TOKEN_VALIDATION_STARTED =
            "Inside validateToken (refresh token) method.";
    public static final String JWT_SERVICE_REFRESH_TOKEN_VALIDATION_FINISHED =
            "Refresh token validated SUCCESSFULLY.";
    public static final String JWT_SERVICE_REFRESH_TOKEN_VALIDATION_FAILED =
            "Refresh token [{}] FAILED to be validated.";


    //User
    public static final String USER_ENTITY_ENCRYPTING_PASSWORD = "Encrypting User's password";
    public static final String USER_ENTITY_CREATED_OBJECT = "Created User object";
    public static final String USER_ENTITY_PERSISTING = "Persisting User object";
    public static final String USER_ENTITY_PERSISTED_SUCCESSFULLY = "Persisted User object!";

    //FunctionResponseMapper
    public static final String RESPONSE_JSON_FAILED = "Failed to convert Object body to JSON error:{{}}";
}
