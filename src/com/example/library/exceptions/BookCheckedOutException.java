package com.example.library.exceptions;

public class BookCheckedOutException extends BookException {
    public BookCheckedOutException(String bookId) {
        super("Book is already checked out: " + bookId);
    }
}
