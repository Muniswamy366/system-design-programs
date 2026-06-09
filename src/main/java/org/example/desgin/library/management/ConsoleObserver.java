package org.example.desgin.library.management;

class ConsoleObserver implements LibraryObserver {
    @Override
    public void onBookAvailable(Book book, String memberId) {
        System.out.println("  [Notification] '" + book.title + "' is now available for member " + memberId);
    }
}