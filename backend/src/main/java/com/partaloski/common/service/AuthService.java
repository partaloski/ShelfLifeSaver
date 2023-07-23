package com.partaloski.common.service;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.auth.model.auth.TokenAuthContext;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.domain.User;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.exception.NotFoundException;
import com.partaloski.common.model.aws.AuthPolicy;

public interface AuthService {
    AuthPolicy authorize(TokenAuthContext tokenAuthContext)
            throws BadRequestException, JsonProcessingException;

    TokenResponseContext generateTokenResponse(User user)
            throws BadRequestException, JsonProcessingException;

    DecodedJWT decodeToken(String token);

    TokenResponseContext validateAndRefreshTokens(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException;
}
