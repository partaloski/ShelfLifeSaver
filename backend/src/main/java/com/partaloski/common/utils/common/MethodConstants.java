package com.partaloski.common.utils.common;

import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class MethodConstants {
    private MethodConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String USER_DATA_PATH = "/users/data";
    public static final String LOGIN_PATH = "/users/auth/login";
    public static final String REFRESH_TOKEN_PATH = "/users/auth/refresh-token";
    public static final String REGISTER_PATH = "/users/register";
}
