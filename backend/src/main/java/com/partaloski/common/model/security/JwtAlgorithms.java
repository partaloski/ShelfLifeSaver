package com.partaloski.common.model.security;

import com.auth0.jwt.algorithms.Algorithm;

import lombok.Data;

import java.io.UnsupportedEncodingException;

@Data
public class JwtAlgorithms {
    private Algorithm refreshTokenAlgorithm;
    private Algorithm accessTokenAlgorithm;

    public JwtAlgorithms(String accessTokenAlgorithmSecret, String refreshTokenAlgorithmSecret)
            throws UnsupportedEncodingException {

        accessTokenAlgorithm = Algorithm.HMAC256(accessTokenAlgorithmSecret);
        refreshTokenAlgorithm = Algorithm.HMAC512(refreshTokenAlgorithmSecret);
    }
}
