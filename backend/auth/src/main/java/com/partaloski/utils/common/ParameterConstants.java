package com.partaloski.utils.common;

import static com.partaloski.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class ParameterConstants {
    private ParameterConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String PATH_PARAM = "path";
    public static final String HEADERS_PARAM = "headers";
    public static final String BODY_PARAM = "body";
    public static final String HTTP_METHOD_PARAM = "httpMethod";

    public static final String SM_REFRESH_TOKEN_SECRET_PARAM = "RefreshTokenSecret";
    public static final String SM_ACCESS_TOKEN_SECRET_PARAM = "AccessTokenSecret";

    public static final String AUTH_LOGIN_USER_PARAM = "user";
    public static final String AUTH_LOGIN_PASSWORD_PARAM = "password";
    public static final String AUTH_REFRESH_TOKEN_PARAM = "refreshToken";

    public static final String AUTH_HEADER = "Authorization";

    public static final String USER_REGISTRATION_FIRST_NAME = "firstName";
    public static final String USER_REGISTRATION_LAST_NAME = "lastName";
    public static final String USER_REGISTRATION_USERNAME = "username";
    public static final String USER_REGISTRATION_EMAIL = "email";
    public static final String USER_REGISTRATION_PASSWORD = "password";

}
