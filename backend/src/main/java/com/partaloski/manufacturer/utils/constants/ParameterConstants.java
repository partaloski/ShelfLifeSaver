package com.partaloski.manufacturer.utils.constants;

import com.partaloski.common.utils.common.CommonExceptionConstants;

public class ParameterConstants {
    private ParameterConstants() {
        throw new IllegalStateException(
                CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static final String MANUFACTURER_NAME_PARAM = "name";
    public static final String MANUFACTURER_NAME_SEARCH_PARAM = "q";
    public static final String MANUFACTURER_SORT_BY_PARAM = "sortBy";
}
