package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public class NotImplementedException extends Exception implements BaseException {
    public NotImplementedException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getResultCode() {
        return HttpStatus.METHOD_NOT_ALLOWED;
    }
}
