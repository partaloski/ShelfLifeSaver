package com.partaloski.family.utils.constants;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;

public class ParameterConstants {
    private ParameterConstants() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String FAMILY_NAME_PARAM = "name";
    public static final String FAMILY_CODE_PARAM = "code";
}
