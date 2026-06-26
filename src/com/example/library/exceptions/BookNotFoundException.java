package com.example.library.exceptions;

public class BookNotFoundException extends BookException {
    public BookNotFoundException(String bookId) {
        super("Book not found: " + bookId);
    }
}
