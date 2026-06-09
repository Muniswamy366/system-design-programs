package org.example.desgin.library.management;

import java.util.ArrayList;
import java.util.List;

class Member {
    final String id;
    final String name;
    final int maxBooks;
    private final List<String> activeLoans = new ArrayList<>();

    Member(String id, String name, int maxBooks) {
        this.id = id;
        this.name = name;
        this.maxBooks = maxBooks;
    }

    boolean canCheckout() { return activeLoans.size() < maxBooks; }
    void addLoan(String loanId) { activeLoans.add(loanId); }
    void removeLoan(String loanId) { activeLoans.remove(loanId); }
    int activeLoanCount() { return activeLoans.size(); }

    @Override
    public String toString() {
        return "Member(" + name + ", " + activeLoanCount() + "/" + maxBooks + " books)";
    }
}