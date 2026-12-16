package com.legacylibrary.domain;

public class EBook extends Book {
    private final BookFormat format;

    public EBook(String title, String author, String isbn, BookFormat format) {
        super(title, author, isbn);
        if (format == BookFormat.PAPER) {
            throw new IllegalArgumentException("An e-book cannot have the PAPER format");
        }
        this.format = format;
    }

    @Override
    public BookFormat getFormat() {
        return format;
    }
}
