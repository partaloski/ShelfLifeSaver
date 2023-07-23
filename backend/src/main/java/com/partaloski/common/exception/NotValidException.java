package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public class NotValidException extends Exception implements BaseException {
    public NotValidException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getResultCode() {
        return HttpStatus.NOT_ACCEPTABLE;
    }
}
