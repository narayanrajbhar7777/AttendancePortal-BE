package com.java.kg.auth.exception;

public class AuthException extends RuntimeException {
    public AuthException(String message) {
        super(message);
    }

    public AuthException(Throwable t) {
        super(t);
    }

    public AuthException(String message, Throwable e) {
        super(message, e);
    }
}