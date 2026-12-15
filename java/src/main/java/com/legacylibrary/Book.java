package com.legacylibrary;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean borrowed;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return borrowed; }

    public void markAsBorrowed() {
        this.borrowed = true;
    }

    public void borrow(User user) {
        markAsBorrowed();
        user.addLoan(new Loan(this, user));
        if (user.getType() != null && user.getType().equals("STUDENT") && user.getLoans().size() > 3) {
            throw new RuntimeException("Too many loans");
        }
    }
}
