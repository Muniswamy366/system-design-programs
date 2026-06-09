package org.example.desgin.library.management;

interface LibraryObserver {
    void onBookAvailable(Book book, String memberId);
}