package com.partaloski.common.exception;

import software.amazon.awssdk.http.HttpStatusCode;

public class BadRequestException extends Exception implements BaseException{
    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public int getResultCode() {
        return HttpStatusCode.BAD_REQUEST;
    }
}
