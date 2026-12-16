package com.legacylibrary.domain;

import java.util.Objects;

/** Ne promet pas qu'un livre peut être emprunté : seul {@link PaperBook} le promet (LSP). */
public abstract class Book {
    private final String title;
    private final String author;
    private final String isbn;

    protected Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = Objects.requireNonNull(isbn, "isbn");
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public abstract BookFormat getFormat();
}
