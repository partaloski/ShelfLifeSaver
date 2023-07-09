package com.partaloski.service;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.partaloski.exception.BadRequestException;
import com.partaloski.model.auth.TokenResponseContext;
import com.partaloski.model.user.UserDetailsModel;

public interface JwtService {
    void validateAccessToken(String token) throws BadRequestException;
    void validateRefreshToken(String token) throws BadRequestException;
    TokenResponseContext generateTokens(UserDetailsModel userDetails) throws JsonProcessingException;
    DecodedJWT decodeToken(String token);
    boolean tokenHasClaim(DecodedJWT token, String claim);
}
