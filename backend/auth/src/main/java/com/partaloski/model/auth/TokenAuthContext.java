package com.partaloski.model.auth;

public record TokenAuthContext(String type, String authorizationToken, String methodArn){
}
