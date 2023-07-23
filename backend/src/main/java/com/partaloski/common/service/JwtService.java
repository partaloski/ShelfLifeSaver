package com.partaloski.common.service;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.auth.model.auth.TokenResponseContext;
import com.partaloski.common.exception.BadRequestException;
import com.partaloski.common.model.user.UserDetailsModel;

public interface JwtService {
    void validateAccessToken(String token) throws BadRequestException;

    void validateRefreshToken(String token) throws BadRequestException;

    TokenResponseContext generateTokens(UserDetailsModel userDetails)
            throws JsonProcessingException;

    DecodedJWT decodeToken(String token);

    boolean tokenHasClaim(DecodedJWT token, String claim);
}
