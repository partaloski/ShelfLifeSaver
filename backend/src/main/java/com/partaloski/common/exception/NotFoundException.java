package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public class NotFoundException extends Exception implements BaseException {
    public NotFoundException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getResultCode() {
        return HttpStatus.NOT_FOUND;
    }
}
