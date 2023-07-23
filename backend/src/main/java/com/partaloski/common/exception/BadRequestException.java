package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public class BadRequestException extends Exception implements BaseException {
    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public HttpStatus getResultCode() {
        return HttpStatus.BAD_REQUEST;
    }
}
