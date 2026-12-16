package com.legacylibrary.domain;

import com.legacylibrary.exception.BookAlreadyBorrowedException;

public class PaperBook extends Book {
    private boolean borrowed;

    public PaperBook(String title, String author, String isbn) {
        super(title, author, isbn);
    }

    @Override
    public BookFormat getFormat() {
        return BookFormat.PAPER;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public Loan borrow(User user) {
        if (borrowed) {
            throw new BookAlreadyBorrowedException(getIsbn());
        }
        Loan loan = new Loan(this, user);
        borrowed = true;
        user.addLoan(loan);
        return loan;
    }
}
