package com.partaloski.common.utils.helper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.BAD_REQUEST_PARAM_NOT_FOUND;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_UTILITY_CLASS_INITIALIZATION;
import static com.partaloski.common.utils.common.ParameterConstants.PATH_PARAM;

import com.fasterxml.jackson.databind.JsonNode;
import com.partaloski.common.exception.BadRequestException;

public class ParameterHelper {
    private ParameterHelper() {
        throw new IllegalStateException(ILLEGAL_UTILITY_CLASS_INITIALIZATION);
    }

    public static String getParameterAsString(JsonNode jsonNode, String param)
            throws BadRequestException {
        return getParameterAsString(jsonNode, param, false);
    }

    public static JsonNode getParameterAsNode(JsonNode jsonNode, String param)
            throws BadRequestException {
        return getParameter(jsonNode, param, false);
    }

    public static JsonNode getNullableParameterAsNode(JsonNode jsonNode, String param)
            throws BadRequestException {
        return getParameter(jsonNode, param, true);
    }

    public static String getParameterAsStringNullable(JsonNode jsonNode, String param)
            throws BadRequestException {
        return getParameterAsString(jsonNode, param, true);
    }

    private static String getParameterAsString(JsonNode jsonNode, String param, boolean isNullable)
            throws BadRequestException {
        return getParameter(jsonNode, param, isNullable).asText();
    }

    private static JsonNode getParameter(JsonNode jsonNode, String param, boolean isNullable)
            throws BadRequestException {
        if ((!isNullable && !jsonNode.hasNonNull(param)) || isNullable && !jsonNode.has(param)) {
            throw new BadRequestException(String.format(BAD_REQUEST_PARAM_NOT_FOUND, param));
        }

        return jsonNode.get(param);
    }

    public static String getPathParameterWithoutQuery(JsonNode jsonNode)
            throws BadRequestException {
        return getParameterAsString(jsonNode, PATH_PARAM);
    }
}
