package com.partaloski.common.exception;

public class AlreadyExistsException extends Exception implements BaseException{
    public AlreadyExistsException(String message){
        super(message);
    }

    @Override
    public int getResultCode() {
        return 400;
    }
}
