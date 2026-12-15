package com.legacylibrary;

public final class BookFactory {

    private BookFactory() {
    }

    public static Book paperBook(String isbn, String title, String author) {
        return new Book(isbn, title, author);
    }

    public static Book eBook(String isbn, String title, String author, String format) {
        return new EBook(isbn, title, author, format);
    }
}
