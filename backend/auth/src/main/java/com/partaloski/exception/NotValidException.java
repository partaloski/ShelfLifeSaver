package com.partaloski.exception;

public class NotValidException extends Exception implements BaseException{
    public NotValidException(String message) {
        super(message);
    }

    @Override
    public int getResultCode() {
        return 400;
    }
}
