package com.partaloski.user.handler;

import static com.partaloski.common.model.common.HttpMethods.GET_METHOD;
import static com.partaloski.common.model.common.HttpMethods.POST_METHOD;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_METHOD_NOT_IMPLEMENTED;

import static com.partaloski.common.utils.common.ExceptionStringsContainer.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.MethodConstants.*;
import static com.partaloski.common.utils.common.ParameterConstants.*;
import static java.util.Objects.isNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.user.model.request.UserManagementFunctionRequest;
import com.partaloski.user.model.user.UserRegistrationModel;
import com.partaloski.user.service.UserService;
import com.partaloski.common.utils.helper.ParameterHelper;

import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets={FunctionError.class})
public class UserManagementFunction {
    @Inject UserService userService;

    @Inject ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(UserManagementFunction.class);

    @Funq("userManagementFunction")
    public Object authorizeUser(UserManagementFunctionRequest request)
            throws JsonProcessingException {
        try {
            String httpMethod = request.getHttpMethod();
            String path = request.getPath();
            String token =
                    !isNull(request.getHeaders()) ? request.getHeaders().getAuthorization() : null;
            JsonNode body = !isNull(request.getBody()) ? objectMapper.readTree(request.getBody()) : null;

            switch (path) {
                case USER_DATA_PATH:
                    switch (httpMethod) {
                        case GET_METHOD:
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
                            String refreshToken =
                                    ParameterHelper.getParameterAsString(
                                            body, AUTH_REFRESH_TOKEN_PARAM);

                            return userService.refreshToken(refreshToken);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                case REGISTER_PATH:
                    switch (httpMethod) {
                        case POST_METHOD:
                            UserRegistrationModel registrationModel =
                                    UserRegistrationModel.builder()
                                            .firstName(
                                                    ParameterHelper.getParameterAsString(
                                                            body, USER_REGISTRATION_FIRST_NAME))
                                            .lastName(
                                                    ParameterHelper.getParameterAsString(
                                                            body, USER_REGISTRATION_LAST_NAME))
                                            .username(
                                                    ParameterHelper.getParameterAsString(
                                                            body, USER_REGISTRATION_USERNAME))
                                            .email(
                                                    ParameterHelper.getParameterAsString(
                                                            body, USER_REGISTRATION_EMAIL))
                                            .password(
                                                    ParameterHelper.getParameterAsString(
                                                            body, USER_REGISTRATION_PASSWORD))
                                            .build();

                            return userService.register(registrationModel);
                        default:
                            throw new IllegalStateException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new IllegalStateException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
