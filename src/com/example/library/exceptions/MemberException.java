package com.example.library.exceptions;

public abstract class MemberException extends BusinessException {
    public MemberException(String message) {
        super(message);
    }

    public MemberException(String message, Throwable cause) {
        super(message, cause);
    }
}
