package com.partaloski.manufacturer.handler;

import static com.partaloski.common.model.common.HttpMethods.GET_METHOD;
import static com.partaloski.common.model.common.HttpMethods.POST_METHOD;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.Constants.AUTHORIZATION_HEADER;
import static com.partaloski.manufacturer.utils.constants.MethodConstants.MANUFACTURERS;
import static com.partaloski.manufacturer.utils.constants.ParameterConstants.*;

import static io.netty.util.internal.StringUtil.EMPTY_STRING;

import static java.util.Objects.isNull;
import static java.util.Objects.requireNonNull;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.function.FunctionResponse;
import com.partaloski.common.utils.helper.ParameterHelper;
import com.partaloski.common.utils.mapper.FunctionResponseMapper;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.model.ManufacturerSortType;
import com.partaloski.manufacturer.service.ManufacturerService;

import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;
import io.quarkus.runtime.annotations.RegisterForReflection;

import jakarta.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets = {FunctionError.class})
public class ManufacturerFunction {
    @Inject ManufacturerService manufacturerService;

    @Inject ObjectMapper objectMapper;

    private static final Logger logger = LoggerFactory.getLogger(ManufacturerFunction.class);

    @Funq("manufacturerFunction")
    public FunctionResponse handleRequest(APIGatewayProxyRequestEvent request) {
        try {
            String httpMethod = request.getHttpMethod();
            String path = request.getPath();
            JsonNode body =
                    !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;

            switch (path) {
                case MANUFACTURERS:
                    switch (httpMethod) {
                        case GET_METHOD:
                            var searchParam =
                                    ParameterHelper.getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            MANUFACTURER_NAME_SEARCH_PARAM,
                                            EMPTY_STRING);

                            var sortByParam =
                                    ParameterHelper.getNullableParameterOrDefault(
                                            request.getQueryStringParameters(),
                                            MANUFACTURER_SORT_BY_PARAM,
                                            ManufacturerSortType.CREATED_AT.name());

                            var listResponse =
                                    manufacturerService.getAll(
                                            searchParam, ManufacturerSortType.valueOf(sortByParam));

                            return FunctionResponseMapper.ok(listResponse);
                        case POST_METHOD:
                            requireNonNull(body);

                            var manufacturerRequestModel =
                                    ManufacturerRequestModel.builder()
                                            .name(
                                                    body.hasNonNull(MANUFACTURER_NAME_PARAM)
                                                            ? body.get(MANUFACTURER_NAME_PARAM)
                                                                    .asText()
                                                            : null)
                                            .build();

                            var manufacturer =
                                    manufacturerService.addManufacturer(
                                            request.getHeaders().get(AUTHORIZATION_HEADER),
                                            manufacturerRequestModel);

                            return FunctionResponseMapper.created(manufacturer);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new NotImplementedException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        } catch (NotFoundException | NotValidException | NotImplementedException ex) {
            logger.error(ex.getMessage(), ex);
            return FunctionResponseMapper.error(ex);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return FunctionResponseMapper.serverError(e);
        }
    }
}
