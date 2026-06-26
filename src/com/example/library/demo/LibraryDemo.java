package com.example.library.demo;

import com.example.library.exceptions.BookCheckedOutException;
import com.example.library.exceptions.BookDamagedException;
import com.example.library.exceptions.BookNotFoundException;
import com.example.library.exceptions.CatalogueUnavailableException;
import com.example.library.exceptions.LibraryException;
import com.example.library.exceptions.MembershipExpiredException;
import com.example.library.exceptions.UnpaidFinesException;
import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.service.LibraryService;

import java.util.HashMap;
import java.util.Map;

public class LibraryDemo {
    public static void main(String[] args) {
        Map<String, Book> catalogue = new HashMap<>();
        catalogue.put("B001", new Book("B001", "Effective Java", 1, false));
        catalogue.put("B002", new Book("B002", "Clean Code", 0, false));
        catalogue.put("B003", new Book("B003", "Algorithms", 1, true));

        Member validMember = new Member("M001", "Priya", false, 0.0);
        Member expiredMember = new Member("M002", "Amit", true, 0.0);
        Member finedMember = new Member("M003", "Sara", false, 12.50);

        LibraryService service = new LibraryService(catalogue);

        borrowBookExample(service, validMember, "B001");
        borrowBookExample(service, validMember, "B002");
        borrowBookExample(service, expiredMember, "B001");
        borrowBookExample(service, finedMember, "B001");
        borrowBookExample(service, validMember, "B003");
        borrowBookExample(service, validMember, "B999");

        infrastructureExample(catalogue, "FAIL_DB");
    }

    private static void borrowBookExample(LibraryService service, Member member, String bookId) {
        System.out.println("\nAttempting to borrow " + bookId + " for " + member.getName());
        try {
            service.borrowBook(member, bookId);
        } catch (BookNotFoundException e) {
            System.err.println("Book error: " + e.getMessage());
        } catch (BookCheckedOutException e) {
            System.err.println("Book error: " + e.getMessage());
        } catch (BookDamagedException e) {
            System.err.println("Book error: " + e.getMessage());
        } catch (MembershipExpiredException e) {
            System.err.println("Member error: " + e.getMessage());
        } catch (UnpaidFinesException e) {
            System.err.println("Member error: " + e.getMessage());
        } catch (LibraryException e) {
            System.err.println("Service error: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Caused by: " + e.getCause());
            }
        } finally {
            System.out.println("Transaction complete.");
        }
    }

    private static void infrastructureExample(Map<String, Book> catalogue, String bookId) {
        System.out.println("\nSimulating infrastructure failure for bookId=" + bookId);
        try (var client = new com.example.library.service.CatalogueClient(catalogue)) {
            client.findBook(bookId);
        } catch (CatalogueUnavailableException e) {
            System.err.println("Infrastructure issue: " + e.getMessage());
            System.err.println("Root cause: " + e.getCause());
        } catch (BookNotFoundException e) {
            System.err.println("Book was not found: " + e.getMessage());
        }
    }
}
