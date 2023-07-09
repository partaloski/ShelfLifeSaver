package com.partaloski.exception;

public class NotFoundException extends Exception implements BaseException{
    public NotFoundException(String message) {
        super(message);
    }

    @Override
    public int getResultCode() {
        return 404;
    }
}
