package com.example.library.exceptions;

public class BookDamagedException extends BookException {
    public BookDamagedException(String bookId) {
        super("Book is damaged and cannot be lent: " + bookId);
    }
}
