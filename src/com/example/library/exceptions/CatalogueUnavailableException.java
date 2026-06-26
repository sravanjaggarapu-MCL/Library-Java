package com.example.library.exceptions;

public class CatalogueUnavailableException extends InfrastructureException {
    public CatalogueUnavailableException(String message) {
        super(message);
    }

    public CatalogueUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
