package com.partaloski.common.utils.helper;

import static com.partaloski.common.utils.common.CommonExceptionConstants.*;
import static com.partaloski.common.utils.common.ParameterConstants.PATH_PARAM;
import static io.netty.util.internal.StringUtil.EMPTY_STRING;
import static java.util.Objects.isNull;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotFoundException;

import java.util.Map;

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

    public static String getNullableQueryParameter(Map<String, String> request, String name) throws NotFoundException {
        return getQueryParameter(request, name, true);
    }
    public static String getNullableQueryParameterOrDefault(Map<String, String> request, String name, String defaultValue) throws NotFoundException {
        var value = getQueryParameter(request, name, true);

        return value.equals(EMPTY_STRING) ? defaultValue : value;
    }
    public static String getRequiredQueryParameter(Map<String, String> request, String name) throws NotFoundException {
        return getQueryParameter(request, name, false);
    }

    private static String getQueryParameter(Map<String, String> request, String name, boolean isNullable) throws NotFoundException {
        if(!isNullable && (isNull(request) || !request.containsKey(name))){
            throw new NotFoundException(String.format(NOT_FOUND_PARAMETER, name));
        }

        if(isNull(request) || !request.containsKey(name)){
            return EMPTY_STRING;
        }

        return request.get(name);
    }
}
