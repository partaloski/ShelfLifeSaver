package com.partaloski.family.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.model.request.FunctionRequest;
import com.partaloski.family.model.FamilyRequestModel;
import com.partaloski.family.service.FamilyService;
import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

import static com.partaloski.common.model.common.HttpMethods.*;
import static com.partaloski.common.utils.common.Constants.OK;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.family.utils.constants.MethodConstants.FAMILIES;
import static com.partaloski.family.utils.constants.ParameterConstants.*;
import static java.util.Objects.isNull;

@RegisterForReflection(targets={FunctionError.class})
public class FamilyFunction{
    private static final Logger logger = LoggerFactory.getLogger(FamilyFunction.class);

    @Inject
    FamilyService familyService;

    @Inject
    ObjectMapper objectMapper;

    @Funq("familyFunction")
    public Object handleRequest(FunctionRequest request) throws JsonProcessingException {
        String httpMethod = request.getHttpMethod();
        String path = request.getPath();
        String token =
                !isNull(request.getHeaders()) ? request.getHeaders().getAuthorization() : null;
        JsonNode body = !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;

        try{
            switch (path){
                case FAMILIES:
                    switch (httpMethod){
                        case GET_METHOD:
                            return familyService.getUserFamily(request.getHeaders().getAuthorization());
                        case POST_METHOD:
                            FamilyRequestModel familyRequestModel =
                                    FamilyRequestModel.builder()
                                            .name(body.hasNonNull(FAMILY_NAME_PARAM)
                                                    ? body.get(FAMILY_NAME_PARAM).asText().trim()
                                                    : null)
                                            .build();

                            return familyService.createFamily(familyRequestModel, token);
                        case PUT_METHOD:
                            String code = body.hasNonNull(FAMILY_CODE_PARAM)
                                    ? body.get(FAMILY_CODE_PARAM).asText()
                                    : null;

                            familyService.addUserToFamily(token, code);
                            return OK;
                        case DELETE_METHOD:
                            familyService.clearUserFamily(token);
                            return OK;
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new IllegalStateException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        }
        catch (Exception e){
            logger.error(e.getMessage());
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
