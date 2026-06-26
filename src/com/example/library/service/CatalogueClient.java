package com.example.library.service;

import com.example.library.exceptions.BookNotFoundException;
import com.example.library.exceptions.CatalogueUnavailableException;
import com.example.library.model.Book;

import java.util.Map;

public class CatalogueClient implements AutoCloseable {
    private final Map<String, Book> books;
    private boolean open = false;

    public CatalogueClient(Map<String, Book> books) {
        this.books = books;
        this.open = true;
    }

    public Book findBook(String bookId) throws BookNotFoundException {
        ensureOpen();

        // Simulate an infrastructure failure for a special ID.
        if ("FAIL_DB".equals(bookId)) {
            throw new CatalogueUnavailableException("Catalogue database is unavailable", new IllegalStateException("Connection timeout"));
        }

        Book book = books.get(bookId);
        if (book == null) {
            throw new BookNotFoundException(bookId);
        }

        return book;
    }

    private void ensureOpen() {
        if (!open) {
            throw new IllegalStateException("Catalogue client is already closed");
        }
    }

    @Override
    public void close() {
        open = false;
    }
}
