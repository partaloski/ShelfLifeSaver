package com.partaloski.manufacturer.utils.constants;

import com.partaloski.common.utils.common.CommonExceptionConstants;

public class ExceptionConstants {
    private ExceptionConstants() {
        throw new IllegalStateException(
                CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    // NotValid
    public static final String NOT_VALID_MANUFACTURER_NAME =
            "The name you provided \"%s\" is not valid.";

    // AlreadyExists
    public static final String ALREADY_EXISTS_MANUFACTURER_NAME_TAKEN =
            "The name you provided \"%s\" is already taken.";

    // NotFound
    public static final String NOT_FOUND_MANUFACTURER_BY_ID =
            "Manufacturer with ID \"%s\" does not exist.";
}
