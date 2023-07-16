package com.partaloski.auth.model.auth;

public record TokenAuthContext(String type, String authorizationToken, String methodArn){
}
