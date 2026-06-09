package org.example.desgin.library.management;

import java.util.UUID;

class BookCopy {
    final String copyId;
    final String isbn;
    boolean available;

    BookCopy(String isbn) {
        this.copyId = UUID.randomUUID().toString().substring(0, 8);
        this.isbn = isbn;
        this.available = true;
    }

    @Override
    public String toString() {
        return "Copy(" + copyId + ", " + (available ? "available" : "checked out") + ")";
    }
}