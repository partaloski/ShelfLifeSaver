package com.partaloski.service;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.domain.User;
import com.partaloski.exception.BadRequestException;
import com.partaloski.exception.NotFoundException;
import com.partaloski.model.auth.TokenAuthContext;
import com.partaloski.model.auth.TokenResponseContext;
import com.partaloski.model.aws.AuthPolicy;

public interface AuthService {
    AuthPolicy authorize(TokenAuthContext tokenAuthContext) throws BadRequestException, JsonProcessingException;

    TokenResponseContext generateTokenResponse(User user) throws BadRequestException, JsonProcessingException;

    DecodedJWT decodeToken(String token);
    TokenResponseContext validateAndRefreshTokens(String token)
            throws BadRequestException, JsonProcessingException, NotFoundException;
}
