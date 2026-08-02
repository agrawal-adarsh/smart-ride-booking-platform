package com.smartride.common.exception;

public class ConflictException extends BusinessException {

    public ConflictException(String errorCode, String message) {
        super(errorCode, message);
    }
}
