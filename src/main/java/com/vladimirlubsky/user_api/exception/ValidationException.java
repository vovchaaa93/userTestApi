package com.vladimirlubsky.user_api.exception;

public class ValidationException extends RuntimeException{
    public ValidationException (String message) {
        super(message);
    }
}
