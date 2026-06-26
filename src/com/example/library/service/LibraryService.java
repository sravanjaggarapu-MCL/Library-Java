package com.example.library.service;

import com.example.library.exceptions.BookCheckedOutException;
import com.example.library.exceptions.BookDamagedException;
import com.example.library.exceptions.CatalogueUnavailableException;
import com.example.library.exceptions.LibraryException;
import com.example.library.exceptions.MembershipExpiredException;
import com.example.library.exceptions.UnpaidFinesException;
import com.example.library.model.Book;
import com.example.library.model.Member;

import java.util.Map;

public class LibraryService {
    private final Map<String, Book> catalogue;

    public LibraryService(Map<String, Book> catalogue) {
        this.catalogue = catalogue;
    }

    public void borrowBook(Member member, String bookId) throws LibraryException {
        if (member.isMembershipExpired()) {
            throw new MembershipExpiredException(member.getId());
        }

        if (member.getUnpaidFines() > 0) {
            throw new UnpaidFinesException(member.getId(), member.getUnpaidFines());
        }

        try (CatalogueClient client = new CatalogueClient(catalogue)) {
            Book book = client.findBook(bookId);

            if (book.isDamaged()) {
                throw new BookDamagedException(bookId);
            }

            if (book.getAvailableCopies() == 0) {
                throw new BookCheckedOutException(bookId);
            }

            book.decrementAvailableCopies();
            System.out.println("Loan issued to " + member.getName() + " for book: " + book.getTitle());
        } catch (CatalogueUnavailableException cause) {
            throw new LibraryException("Unable to borrow book because the catalogue service is unavailable", cause);
        }
    }
}
