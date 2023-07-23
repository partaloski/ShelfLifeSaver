package com.partaloski.manufacturer.utils.constants;

import com.partaloski.common.utils.common.CommonExceptionConstants;

public class MethodConstants {
    private MethodConstants() {
        throw new IllegalStateException(
                CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String MANUFACTURERS = "/manufacturers";
}
