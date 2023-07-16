package com.partaloski.auth.model.auth;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record TokenResponseContext(String accessToken, String refreshToken){
}
