package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public class AlreadyExistsException extends Exception implements BaseException {
    public AlreadyExistsException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getResultCode() {
        return HttpStatus.ALREADY_EXISTS;
    }
}
