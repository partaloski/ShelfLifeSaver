package com.partaloski.common.model.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;

import lombok.Data;

@Data
public class JwtVerifiers {
    private JWTVerifier accessTokenVerifier;
    private JWTVerifier refreshTokenVerifier;

    public JwtVerifiers(JwtAlgorithms jwtAlgorithms) {
        this.accessTokenVerifier = JWT.require(jwtAlgorithms.getAccessTokenAlgorithm()).build();
        this.refreshTokenVerifier = JWT.require(jwtAlgorithms.getRefreshTokenAlgorithm()).build();
    }
}
