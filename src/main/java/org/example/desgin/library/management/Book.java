package org.example.desgin.library.management;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Book {
    final String isbn;
    final String title;
    final String author;
    private final List<BookCopy> copies = new ArrayList<>();
    private final Queue<String> reservationQueue = new LinkedList<>();

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    void addCopy(BookCopy copy) { copies.add(copy); }

    boolean hasAvailableCopy() {
        return copies.stream().anyMatch(c -> c.available);
    }

    BookCopy getAvailableCopy() {
        return copies.stream().filter(c -> c.available).findFirst().orElse(null);
    }

    BookCopy findCopy(String copyId) {
        return copies.stream().filter(c -> c.copyId.equals(copyId)).findFirst().orElse(null);
    }

    int totalCopies() { return copies.size(); }

    long availableCopies() {
        return copies.stream().filter(c -> c.available).count();
    }

    void addReservation(String memberId) {
        if (!reservationQueue.contains(memberId)) {
            reservationQueue.add(memberId);
        }
    }

    String nextReservation() { return reservationQueue.poll(); }
    boolean hasReservations() { return !reservationQueue.isEmpty(); }

    @Override
    public String toString() {
        return "Book(" + title + " by " + author + ", " + availableCopies() + "/" + totalCopies() + " available)";
    }
}