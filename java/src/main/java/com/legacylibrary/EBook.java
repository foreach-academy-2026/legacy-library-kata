package com.legacylibrary;

public class EBook extends Book {
    private final String format; // EPUB, PDF, etc.

    public EBook(String isbn, String title, String author, String format) {
        super(isbn, title, author);
        this.format = format;
    }

    public String getFormat() { return format; }

    @Override
    public void borrow(User user) {
        throw new RuntimeException("Cannot borrow EBooks!");
    }
}
