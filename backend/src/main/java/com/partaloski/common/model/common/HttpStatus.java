package com.partaloski.common.model.common;

public enum HttpStatus {
    OK(200),
    CREATED(201),
    NO_CONTENT(204),
    BAD_REQUEST(400),
    FORBIDDEN(403),
    NOT_FOUND(404),
    METHOD_NOT_ALLOWED(405),
    NOT_ACCEPTABLE(406),
    ALREADY_EXISTS(409),
    SERVER_ERROR(500);
    private final int status;

    HttpStatus(int status) {
        this.status = status;
    }

    public int getStatus() {
        return this.status;
    }
}
