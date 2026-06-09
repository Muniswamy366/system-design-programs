package org.example.desgin.library.management;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final Map<String, Loan> loans = new HashMap<>();
    private final Map<String, String> copyToIsbn = new HashMap<>();
    private final List<LibraryObserver> observers = new ArrayList<>();

    void addObserver(LibraryObserver observer) { observers.add(observer); }

    void addBook(Book book, int numCopies) {
        books.put(book.isbn, book);
        for (int i = 0; i < numCopies; i++) {
            BookCopy copy = new BookCopy(book.isbn);
            book.addCopy(copy);
            copyToIsbn.put(copy.copyId, book.isbn);
        }
    }

    void registerMember(Member member) { members.put(member.id, member); }

    Loan checkout(String memberId, String isbn) {
        Member member = members.get(memberId);
        if (member == null) throw new IllegalArgumentException("Member " + memberId + " not found");
        if (!member.canCheckout())
            throw new IllegalArgumentException(member.name + " has reached checkout limit (" + member.maxBooks + ")");

        Book book = books.get(isbn);
        if (book == null) throw new IllegalArgumentException("Book " + isbn + " not found");

        BookCopy copy = book.getAvailableCopy();
        if (copy == null) throw new IllegalArgumentException("No copies of '" + book.title + "' available");

        copy.available = false;
        Loan loan = new Loan(copy.copyId, memberId);
        loans.put(loan.loanId, loan);
        member.addLoan(loan.loanId);
        System.out.println("  Checked out: '" + book.title + "' (copy " + copy.copyId + ") to " + member.name);
        return loan;
    }

    int returnBook(String loanId, long returnDate) {
        Loan loan = loans.get(loanId);
        if (loan == null) throw new IllegalArgumentException("Loan " + loanId + " not found");

        int fine = loan.calculateFine(returnDate);

        String isbn = copyToIsbn.get(loan.copyId);
        Book book = books.get(isbn);
        BookCopy copy = book.findCopy(loan.copyId);
        if (copy != null) copy.available = true;

        Member member = members.get(loan.memberId);
        member.removeLoan(loanId);
        loans.remove(loanId);

        System.out.println("  Returned: '" + book.title + "' (copy " + loan.copyId + ") by " + member.name + ", fine: " + fine + " cents");

        if (book.hasReservations()) {
            String nextMember = book.nextReservation();
            for (LibraryObserver obs : observers) {
                obs.onBookAvailable(book, nextMember);
            }
        }
        return fine;
    }

    int returnBook(String loanId) {
        return returnBook(loanId, System.currentTimeMillis());
    }

    void reserveBook(String memberId, String isbn) {
        Book book = books.get(isbn);
        if (book == null) throw new IllegalArgumentException("Book " + isbn + " not found");
        book.addReservation(memberId);
        System.out.println("  Reservation placed: '" + book.title + "' for member " + memberId);
    }

    List<Book> search(SearchStrategy strategy, String query) {
        return strategy.search(books.values(), query);
    }

    public static void main(String[] args) {
        Library library = new Library();
        library.addObserver(new ConsoleObserver());

        System.out.println("--- Setup ---");
        library.addBook(new Book("978-0-13-468599-1", "The Pragmatic Programmer", "David Thomas"), 3);
        library.addBook(new Book("978-0-201-63361-0", "Design Patterns", "Gang of Four"), 2);
        library.addBook(new Book("978-0-596-51774-8", "JavaScript: The Good Parts", "Douglas Crockford"), 1);

        Member alice = new Member("m1", "Alice", 3);
        Member bob = new Member("m2", "Bob", 2);
        library.registerMember(alice);
        library.registerMember(bob);

        System.out.println("\n--- Checkouts ---");
        Loan loan1 = library.checkout("m1", "978-0-13-468599-1");
        Loan loan2 = library.checkout("m2", "978-0-201-63361-0");
        Loan loan3 = library.checkout("m1", "978-0-596-51774-8");

        System.out.println("\n--- Search ---");
        List<Book> results = library.search(new TitleSearch(), "pragmatic");
        System.out.println("  Title search 'pragmatic': " + results);

        results = library.search(new AuthorSearch(), "crockford");
        System.out.println("  Author search 'crockford': " + results);

        results = library.search(new ISBNSearch(), "978-0-201-63361-0");
        System.out.println("  ISBN search: " + results);

        System.out.println("\n--- Reservation ---");
        library.reserveBook("m2", "978-0-596-51774-8");

        System.out.println("\n--- Returns ---");
        // Simulate late return (21 days after checkout)
        long lateReturn = System.currentTimeMillis() + 21L * 24 * 60 * 60 * 1000;
        int fine = library.returnBook(loan3.loanId, lateReturn);
        System.out.println("  Fine amount: " + fine + " cents");

        library.returnBook(loan1.loanId);

        System.out.println("\n  Alice: " + alice);
        System.out.println("  Bob: " + bob);

        System.out.println("\n--- Checkout Limit ---");
        library.checkout("m2", "978-0-13-468599-1");
        try {
            library.checkout("m2", "978-0-596-51774-8");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught expected error: " + e.getMessage());
        }

        System.out.println("\nAll scenarios completed.");
    }
}