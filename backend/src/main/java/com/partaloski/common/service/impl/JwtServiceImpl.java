package com.partaloski.common.service.impl;

import static com.partaloski.common.utils.common.CommonExceptionConstants.BAD_REQUEST_TOKEN_NOT_VALID;
import static com.partaloski.common.utils.common.Constants.ACCESS_TOKEN_VALID_FOR_MILLISECONDS;
import static com.partaloski.common.utils.common.Constants.REFRESH_TOKEN_VALID_FOR_MILLISECONDS;
import static com.partaloski.common.utils.common.LoggerStringsContainer.*;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.model.security.JwtAlgorithms;
import com.partaloski.common.model.security.JwtVerifiers;
import com.partaloski.common.model.user.UserDetailsModel;
import com.partaloski.common.service.JwtService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;
import jakarta.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;

@Default
@ApplicationScoped
public class JwtServiceImpl implements JwtService {
    private static final Logger logger = LoggerFactory.getLogger(JwtServiceImpl.class);
    @Inject JwtVerifiers jwtVerifiers;

    @Inject JwtAlgorithms jwtAlgorithms;

    @Inject ObjectMapper objectMapper;

    @Override
    public void validateAccessToken(String token) throws BadRequestException {
        try {
            logger.info(JWT_SERVICE_TOKEN_VALIDATION_STARTED);

            jwtVerifiers.getAccessTokenVerifier().verify(token);

            logger.info(JWT_SERVICE_TOKEN_VALIDATION_FINISHED);
        } catch (Exception e) {
            logger.error(JWT_SERVICE_TOKEN_VALIDATION_FAILED, token);
            throw new BadRequestException(BAD_REQUEST_TOKEN_NOT_VALID, e);
        }
    }

    @Override
    public void validateRefreshToken(String token) throws BadRequestException {
        try {
            logger.info(JWT_SERVICE_REFRESH_TOKEN_VALIDATION_STARTED);

            jwtVerifiers.getRefreshTokenVerifier().verify(token);

            logger.info(JWT_SERVICE_REFRESH_TOKEN_VALIDATION_FINISHED);
        } catch (Exception e) {
            logger.error(JWT_SERVICE_REFRESH_TOKEN_VALIDATION_FAILED, token);
            throw new BadRequestException(BAD_REQUEST_TOKEN_NOT_VALID, e);
        }
    }

    @Override
    public TokenResponseContext generateTokens(UserDetailsModel userDetails)
            throws JsonProcessingException {
        var accessToken =
                JWT.create()
                        .withSubject(objectMapper.writeValueAsString(userDetails))
                        .withExpiresAt(
                                new Date(
                                        System.currentTimeMillis()
                                                + ACCESS_TOKEN_VALID_FOR_MILLISECONDS))
                        .sign(jwtAlgorithms.getAccessTokenAlgorithm());

        var refreshToken =
                JWT.create()
                        .withSubject(objectMapper.writeValueAsString(userDetails))
                        .withExpiresAt(
                                new Date(
                                        System.currentTimeMillis()
                                                + REFRESH_TOKEN_VALID_FOR_MILLISECONDS))
                        .sign(jwtAlgorithms.getRefreshTokenAlgorithm());

        return new TokenResponseContext(accessToken, refreshToken);
    }

    @Override
    public DecodedJWT decodeToken(String token) {
        return JWT.decode(token);
    }

    @Override
    public boolean tokenHasClaim(DecodedJWT token, String claim) {
        return token.getClaims().containsKey(claim);
    }
}