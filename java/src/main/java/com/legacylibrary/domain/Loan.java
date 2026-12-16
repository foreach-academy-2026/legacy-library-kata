package com.legacylibrary.domain;

import java.time.LocalDate;

public class Loan {
    private static final int LOAN_DURATION_DAYS = 14;

    private final PaperBook book;
    private final User user;
    private final LocalDate loanDate;
    private final LocalDate dueDate;

    Loan(PaperBook book, User user) {
        this.book = book;
        this.user = user;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(LOAN_DURATION_DAYS);
    }

    public PaperBook getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
