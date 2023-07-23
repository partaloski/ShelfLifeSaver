package com.partaloski.family.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class MethodConstants {
    private MethodConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String FAMILIES = "/families";
}
