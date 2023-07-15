package com.partaloski.handler;

import static com.partaloski.model.common.HttpMethods.GET_METHOD;
import static com.partaloski.model.common.HttpMethods.POST_METHOD;
import static com.partaloski.utils.common.ExceptionStringsContainer.ILLEGAL_METHOD_NOT_IMPLEMENTED;
import static com.partaloski.utils.common.MethodConstants.*;
import static com.partaloski.utils.common.ParameterConstants.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.model.user.UserRegistrationModel;
import com.partaloski.service.UserService;
import com.partaloski.utils.helper.ParameterHelper;

import io.quarkus.funqy.Funq;

import jakarta.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserManagementFunction {
    @Inject UserService userService;

    @Inject ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(UserManagementFunction.class);

    @Funq("userManagementFunction")
    public Object authorizeUser(String request) throws JsonProcessingException {
        JsonNode requestJson = objectMapper.readTree(request);
        try {
            String httpMethod =
                    ParameterHelper.getParameterAsString(requestJson, HTTP_METHOD_PARAM);
            String path = ParameterHelper.getPathParameterWithoutQuery(requestJson);
            JsonNode headers = ParameterHelper.getParameterAsNode(requestJson, HEADERS_PARAM);
            JsonNode body = ParameterHelper.getNullableParameterAsNode(requestJson, BODY_PARAM);

            switch (path) {
                case USER_DATA_PATH:
                    switch (httpMethod) {
                        case GET_METHOD:
                            String token = headers.get(AUTH_HEADER).asText();

                            return userService.getUserDetails(token);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                case LOGIN_PATH:
                    switch (httpMethod) {
                        case POST_METHOD:
                            String user =
                                    ParameterHelper.getParameterAsString(
                                            body, AUTH_LOGIN_USER_PARAM);
                            String password =
                                    ParameterHelper.getParameterAsString(
                                            body, AUTH_LOGIN_PASSWORD_PARAM);

                            return userService.login(user, password);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                case REFRESH_TOKEN_PATH:
                    switch (httpMethod) {
                        case POST_METHOD:
                            String token =
                                    ParameterHelper.getParameterAsString(
                                            body, AUTH_REFRESH_TOKEN_PARAM);

                            return userService.refreshToken(token);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                case REGISTER_PATH:
                    switch (httpMethod) {
                        case POST_METHOD:
                            UserRegistrationModel userRegistrationModel =
                                    objectMapper.readValue(
                                            body.asText(), UserRegistrationModel.class);

                            logger.info("INSIDE OF REGISTER/POST!");
                            logger.info(userRegistrationModel.toString());
                            logger.info("-------------------------------");

                            return userService.register(userRegistrationModel);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
