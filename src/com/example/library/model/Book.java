package com.example.library.model;

public class Book {
    private final String id;
    private final String title;
    private int availableCopies;
    private boolean damaged;

    public Book(String id, String title, int availableCopies, boolean damaged) {
        this.id = id;
        this.title = title;
        this.availableCopies = availableCopies;
        this.damaged = damaged;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public boolean isDamaged() {
        return damaged;
    }

    public void decrementAvailableCopies() {
        if (availableCopies > 0) {
            availableCopies--;
        }
    }
}
