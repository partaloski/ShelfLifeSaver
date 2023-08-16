package com.partaloski.family.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class ExceptionStringsConstants {
    private ExceptionStringsConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    // NotValid
    public static final String NOT_VALID_FAMILY_NAME = "The family name \"%s\" is not valid.";

    // AlreadyExists
    public static final String ALREADY_EXISTS_FAMILY_NAME_TAKEN =
            "The family name \"%s\" is already taken.";

    // NotFound
    public static final String NOT_FOUND_FAMILY_WITH_ID = "Family with ID \"%s\" does not exist.";
    public static final String NOT_FOUND_FAMILY_WITH_CODE =
            "Family with code \"%s\" cannot be found.";
}
