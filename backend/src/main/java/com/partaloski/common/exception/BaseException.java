package com.partaloski.common.exception;

import com.partaloski.common.model.common.HttpStatus;

public interface BaseException {
    HttpStatus getResultCode();
}
