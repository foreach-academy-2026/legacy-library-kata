package com.legacylibrary.domain;

public final class BookFactory {

    private BookFactory() {
    }

    public static Book create(String title, String author, String isbn, BookFormat format) {
        return switch (format) {
            case PAPER -> new PaperBook(title, author, isbn);
            case PDF, EPUB -> new EBook(title, author, isbn, format);
        };
    }
}
