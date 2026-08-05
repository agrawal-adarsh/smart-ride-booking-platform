package com.smartride.user.exception;

public class MobileNumberAlreadyExistsException extends RuntimeException {

    public MobileNumberAlreadyExistsException(String mobileNumber) {
        super("User already exists with mobile number : " + mobileNumber);
    }

}