package com.partaloski.manufacturer.handler;

import static com.partaloski.common.model.common.HttpMethods.GET_METHOD;
import static com.partaloski.common.model.common.HttpMethods.POST_METHOD;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.Constants.OK;
import static com.partaloski.manufacturer.utils.constants.MethodConstants.MANUFACTURERS;
import static com.partaloski.manufacturer.utils.constants.ParameterConstants.MANUFACTURER_NAME_PARAM;

import static java.util.Objects.isNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.function.FunctionResponse;
import com.partaloski.common.utils.mapper.FunctionResponseMapper;
import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.model.ManufacturerSearchFunctionRequest;
import com.partaloski.manufacturer.service.ManufacturerService;

import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;

import jakarta.ws.rs.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets={FunctionError.class})
public class ManufacturerFunction {
    @Inject ManufacturerService manufacturerService;

    @Inject ObjectMapper objectMapper;

    private static final Logger logger = LoggerFactory.getLogger(ManufacturerFunction.class);

    @Funq("manufacturerFunction")
    public FunctionResponse handleRequest(ManufacturerSearchFunctionRequest request)
            throws JsonProcessingException, NotValidException {
        String httpMethod = request.getHttpMethod();
        String path = request.getPath();
        JsonNode body =
                !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;

        try {
            switch (path) {
                case MANUFACTURERS:
                    switch (httpMethod) {
                        case GET_METHOD:
                            var listResponse = manufacturerService.getAll(
                                    request.getQueryParams().getSearchParam());

                            return FunctionResponseMapper.ok(listResponse);
                        case POST_METHOD:
                            var manufacturerRequestModel =
                                    ManufacturerRequestModel.builder()
                                            .name(
                                                    body.hasNonNull(MANUFACTURER_NAME_PARAM)
                                                            ? body.get(MANUFACTURER_NAME_PARAM)
                                                                    .asText()
                                                            : null)
                                            .build();

                            manufacturerService.addManufacturer(manufacturerRequestModel);
                            return FunctionResponseMapper.ok(OK);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new NotImplementedException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        }
        catch (NotFoundException | NotValidException | NotImplementedException ex){
            logger.error(ex.getMessage());
            return FunctionResponseMapper.error(ex);
        }
        catch (Exception e) {
            logger.error(e.getMessage());
            return FunctionResponseMapper.serverError(e);
        }
    }
}
