package com.legacylibrary;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDate;

public class Loan {
    private final Book book;
    @JsonIgnoreProperties("loans") // évite une boucle infinie en JSON : user -> loans -> user -> ...
    private final User user;
    private final LocalDate loanDate;
    private final LocalDate dueDate;

    public Loan(Book book, User user) {
        this.book = book;
        this.user = user;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
    }

    public Book getBook() { return book; }
    @JsonIgnoreProperties("loans")
    public User getUser() { return user; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
}
