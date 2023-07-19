package com.partaloski.user.handler;

import static com.partaloski.common.model.common.HttpMethods.GET_METHOD;
import static com.partaloski.common.model.common.HttpMethods.POST_METHOD;
import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_METHOD_NOT_IMPLEMENTED;

import static com.partaloski.common.utils.common.CommonExceptionConstants.ILLEGAL_REQUEST_NOT_IMPLEMENTED;
import static com.partaloski.common.utils.common.MethodConstants.*;
import static com.partaloski.common.utils.common.ParameterConstants.*;
import static java.util.Objects.isNull;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.exception.AlreadyExistsException;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.exception.NotValidException;
import com.partaloski.common.model.function.FunctionRequest;
import com.partaloski.common.model.function.FunctionResponse;
import com.partaloski.common.utils.mapper.FunctionResponseMapper;
import com.partaloski.user.model.user.UserRegistrationModel;
import com.partaloski.user.service.UserService;
import com.partaloski.common.utils.helper.ParameterHelper;

import io.quarkus.amazon.lambda.runtime.FunctionError;
import io.quarkus.funqy.Funq;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.inject.Inject;

import jakarta.ws.rs.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RegisterForReflection(targets={FunctionError.class})
public class UserManagementFunction {
    @Inject UserService userService;

    @Inject ObjectMapper objectMapper;
    private static final Logger logger = LoggerFactory.getLogger(UserManagementFunction.class);

    @Funq("userManagementFunction")
    public FunctionResponse authorizeUser(FunctionRequest request)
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
                            var userData = userService.getUserDetails(token);

                            return FunctionResponseMapper.ok(userData);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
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

                            var loginResult = userService.login(user, password);

                            return FunctionResponseMapper.ok(loginResult);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                case REFRESH_TOKEN_PATH:
                    switch (httpMethod) {
                        case POST_METHOD:
                            String refreshToken =
                                    ParameterHelper.getParameterAsString(
                                            body, AUTH_REFRESH_TOKEN_PARAM);

                            var refreshResult = userService.refreshToken(refreshToken);

                            return FunctionResponseMapper.ok(refreshResult);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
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

                            var userRegistrationId = userService.register(registrationModel);

                            return FunctionResponseMapper.ok(userRegistrationId);
                        default:
                            throw new NotImplementedException(ILLEGAL_METHOD_NOT_IMPLEMENTED);
                    }
                default:
                    throw new NotImplementedException(ILLEGAL_REQUEST_NOT_IMPLEMENTED);
            }
        }
        catch (NotFoundException | NotValidException | NotImplementedException | AlreadyExistsException |
               BadRequestException ex){
            logger.error(ex.getMessage());
            return FunctionResponseMapper.error(ex);
        }
        catch (Exception e) {
            logger.error(e.getMessage());
            return FunctionResponseMapper.serverError(e);
        }
    }
}
