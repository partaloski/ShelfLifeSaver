package com.partaloski.common.utils.common;

public class CommonExceptionConstants {
    private CommonExceptionConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    // IllegalStateException
    public static final String ILLEGAL_UTILITY_CLASS_INITIALIZATION =
            "Utility class, should not be initialized";
    public static final String ILLEGAL_METHOD_NOT_IMPLEMENTED = "HTTP Method not implemented!";
    public static final String ILLEGAL_REQUEST_NOT_IMPLEMENTED = "Request Mapping not implemented!";

    // RuntimeException
    public static final String RUNTIME_DATABASE_CONFIG_FAILED_CREATION =
            "Database Instance Config failed to be created.";
    public static final String RUNTIME_JWT_VERIFIERS_FAILED_CREATION =
            "JWTVerifiers creation failed.";
    public static final String RUNTIME_JWT_ALGORITHMS_FAILED_CREATION =
            "JWTAlgorithms creation failed.";
    public static final String RUNTIME_AUTH_HANDLER_FAILED =
            "ApiAuthorizationHandler threw an exception!";

    // NotImplementedException
    public static final String NOT_IMPLEMENTED_EXPIRY_STATUS =
            "FindAllForUser not implemented %s";

    // BadRequestException
    public static final String BAD_REQUEST_TOKEN_NOT_VALID = "The provided token is not valid.";
    public static final String BAD_REQUEST_USER_FAILED_AUTHORIZATION =
            "User failed to be authenticated";
    public static final String BAD_REQUEST_PARAM_NOT_FOUND =
            "Parameter \"%s\" not found in request!";

    // NotFoundException
    public static final String NOT_FOUND_USER_WITH_EMAIL =
            "User with E-Mail \"%s\" does not exist.";
    public static final String NOT_FOUND_USER_WITH_ID = "User with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_USER_WITH_USER_AUTH =
            "Please make sure that your username/email and password combination is correct.";

    // AlreadyExistsException
    public static final String ALREADY_EXISTS_USER_WITH_EMAIL =
            "User with E-Mail \"%s\" is already registered.";
    public static final String ALREADY_EXISTS_USER_WITH_USERNAME =
            "User with Username \"%s\" is already registered.";

    // NotValidException
    public static final String NOT_VALID_USER_PASSWORD =
            "The password that you provided is not valid! The password"
                    + " must contain at least one uppercase letter, at least one lowercase letter, one number, one special "
                    + "character and of minimum length of 8 characters.";
    public static final String NOT_VALID_USER_USERNAME =
            "The username that you provided is not valid! The username "
                    + "must contain at least 6 characters and up to 30 characters. All the characters must be small letters "
                    + "(a-z), numbers (0-9) or symbols ( . _ - )";
    public static final String NOT_VALID_USER_EMAIL = "The email that you provided is not valid!";

    public static final String NOT_FOUND_PARAMETER = "The parameter with name \"%s\" does not exist in query params!";
}
