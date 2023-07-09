package com.partaloski.utils.common;

import static com.partaloski.utils.common.ExceptionStringsContainer.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class DatabaseConstants {
    private DatabaseConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String DB_CREDENTIALS_PARAM = "DatabaseCredentialsSecret";
    public static final String USERNAME_PARAM = "username";
    public static final String PASSWORD_PARAM = "password";
}

