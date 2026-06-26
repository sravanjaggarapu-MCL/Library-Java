package com.example.library.exceptions;

public abstract class BookException extends BusinessException {
    public BookException(String message) {
        super(message);
    }

    public BookException(String message, Throwable cause) {
        super(message, cause);
    }
}
