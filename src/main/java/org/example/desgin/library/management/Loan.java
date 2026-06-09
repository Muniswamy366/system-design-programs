package org.example.desgin.library.management;

import java.util.UUID;

class Loan {
    static final int FINE_PER_DAY = 25;
    final String loanId;
    final String copyId;
    final String memberId;
    final long checkoutDate;
    final long dueDate;

    Loan(String copyId, String memberId, int loanDays) {
        this.loanId = UUID.randomUUID().toString().substring(0, 8);
        this.copyId = copyId;
        this.memberId = memberId;
        this.checkoutDate = System.currentTimeMillis();
        this.dueDate = checkoutDate + (long) loanDays * 24 * 60 * 60 * 1000;
    }

    Loan(String copyId, String memberId) {
        this(copyId, memberId, 14);
    }

    int calculateFine(long returnDate) {
        if (returnDate <= dueDate) return 0;
        long overdueDays = (returnDate - dueDate) / (24 * 60 * 60 * 1000);
        return (int) overdueDays * FINE_PER_DAY;
    }
}
