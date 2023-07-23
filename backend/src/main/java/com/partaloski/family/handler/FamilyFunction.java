package com.partaloski.family.handler;

import static com.partaloski.common.model.common.HttpMethods.*;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.Constants.AUTHORIZATION_HEADER;
import static com.partaloski.common.utils.common.Constants.OK;
import static com.partaloski.family.utils.constants.MethodConstants.FAMILIES;
import static com.partaloski.family.utils.constants.ParameterConstants.*;

import static java.util.Objects.isNull;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.exception.*;
import com.partaloski.common.model.function.FunctionResponse;
import com.partaloski.common.utils.mapper.FunctionResponseMapper;
import com.partaloski.family.model.FamilyRequestModel;
import com.partaloski.family.service.FamilyService;

import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;
import io.quarkus.runtime.annotations.RegisterForReflection;

import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets = {FunctionError.class})
public class FamilyFunction {
    private static final Logger logger = LoggerFactory.getLogger(FamilyFunction.class);

    @Inject FamilyService familyService;

    @Inject ObjectMapper objectMapper;

    @Funq("familyFunction")
    public FunctionResponse handleRequest(APIGatewayProxyRequestEvent request) {
        try {
            String httpMethod = request.getHttpMethod();
            String path = request.getPath();
            String token = request.getHeaders().get(AUTHORIZATION_HEADER);
            JsonNode body =
                    !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;

            switch (path) {
                case FAMILIES:
                    switch (httpMethod) {
                        case GET_METHOD:
                            var listResponse = familyService.getUserFamily(token);
                            return FunctionResponseMapper.ok(listResponse);
                        case POST_METHOD:
                            FamilyRequestModel familyRequestModel =
                                    FamilyRequestModel.builder()
                                            .name(
                                                    body.hasNonNull(FAMILY_NAME_PARAM)
                                                            ? body.get(FAMILY_NAME_PARAM)
                                                                    .asText()
                                                                    .trim()
                                                            : null)
                                            .build();

                            var creationResponse =
                                    familyService.createFamily(familyRequestModel, token);
                            return FunctionResponseMapper.created(creationResponse);
                        case PUT_METHOD:
                            String code =
                                    body.hasNonNull(FAMILY_CODE_PARAM)
                                            ? body.get(FAMILY_CODE_PARAM).asText()
                                            : null;

                            familyService.addUserToFamily(token, code);
                            return FunctionResponseMapper.ok(OK);
                        case DELETE_METHOD:
                            familyService.clearUserFamily(token);
                            return FunctionResponseMapper.deleted(OK);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new NotImplementedException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        } catch (NotFoundException | NotValidException | NotImplementedException ex) {
            logger.error(ex.getMessage());
            return FunctionResponseMapper.error(ex);
        } catch (Exception e) {
            logger.error(e.getMessage());
            return FunctionResponseMapper.serverError(e);
        }
    }
}
