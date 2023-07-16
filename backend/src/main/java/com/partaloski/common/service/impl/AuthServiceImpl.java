package com.partaloski.common.service.impl;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.common.domain.User;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.auth.model.auth.TokenAuthContext;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.model.aws.AuthPolicy;
import com.partaloski.common.model.aws.PolicyDocument;
import com.partaloski.common.model.common.HttpMethods;
import com.partaloski.common.model.user.UserDetailsModel;
import com.partaloski.common.service.AuthService;
import com.partaloski.common.service.JwtService;
import com.partaloski.user.utils.mapper.UserMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

import static com.partaloski.common.utils.common.Constants.*;
import static com.partaloski.common.utils.common.ExceptionStringsContainer.NOT_FOUND_USER_WITH_ID;

@ApplicationScoped
public class AuthServiceImpl implements AuthService {
    @Inject
    JwtService jwtService;

    @Inject
    ObjectMapper objectMapper;

    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Override
    public AuthPolicy authorize(TokenAuthContext tokenAuthContext)
            throws JsonProcessingException {
        String token = tokenAuthContext.authorizationToken();
        String methodArn = tokenAuthContext.methodArn();
        var decodedToken = decodeToken(token);

        UserDetailsModel userDetailsModel =
                objectMapper.readValue(decodedToken.getSubject(), UserDetailsModel.class);

        List<String> method = Arrays.asList(methodArn.split(":"));
        List<String> methodResource = Arrays.asList(method.get(METHOD_RESOURCE_PATH).split("/"));
        List<String> endpointUrl =
                Arrays.asList(
                        method.get(METHOD_RESOURCE_PATH)
                                .split(methodResource.get(METHOD_HTTP_REQUEST_VALUE)));

        try {
            jwtService.validateAccessToken(token);

            var user = validateTokenAndGetUser(token);

            return new AuthPolicy(
                    user.getId().toString(),
                    PolicyDocument.getAllowOnePolicy(
                            method.get(METHOD_REGION),
                            method.get(METHOD_AWS_ACCOUNT),
                            methodResource.get(METHOD_REST_API_ID),
                            methodResource.get(METHOD_STAGE),
                            HttpMethods.valueOf(methodResource.get(METHOD_HTTP_REQUEST_VALUE)),
                            endpointUrl.get(METHOD_ENDPOINT_URL)));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error(e.getMessage(), e);

            return new AuthPolicy(
                    userDetailsModel.getId().toString(),
                    PolicyDocument.getDenyOnePolicy(
                            method.get(METHOD_REGION),
                            method.get(METHOD_AWS_ACCOUNT),
                            methodResource.get(METHOD_REST_API_ID),
                            methodResource.get(METHOD_STAGE),
                            HttpMethods.valueOf(methodResource.get(METHOD_HTTP_REQUEST_VALUE)),
                            endpointUrl.get(METHOD_ENDPOINT_URL)));
        }
    }

    @Override
    public TokenResponseContext generateTokenResponse(User user) throws JsonProcessingException {
        return jwtService.generateTokens(UserMapper.mapToModel(user));
    }

    @Override
    public DecodedJWT decodeToken(String token) {
        return jwtService.decodeToken(token);
    }

    private User validateTokenAndGetUser(String token)
            throws JsonProcessingException, NotFoundException {
        DecodedJWT decodedJWT = decodeToken(token);

        UserDetailsModel userDetailsModel =
                objectMapper.readValue(decodedJWT.getSubject(), UserDetailsModel.class);

        return User.findUserById(userDetailsModel.getId())
                .orElseThrow(
                        () ->
                                new NotFoundException(
                                        String.format(
                                                NOT_FOUND_USER_WITH_ID, userDetailsModel.getId())));
    }

    @Override
    public TokenResponseContext validateAndRefreshTokens(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException {
        jwtService.validateRefreshToken(token);

        var user = validateTokenAndGetUser(token);

        return generateTokenResponse(user);
    }
}
