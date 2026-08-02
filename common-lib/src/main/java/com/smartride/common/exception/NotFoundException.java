package com.smartride.common.exception;

public class NotFoundException extends BusinessException {

    public NotFoundException(String errorCode, String message) {
        super(errorCode, message);
    }
}