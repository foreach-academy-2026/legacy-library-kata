package com.legacylibrary.exception;

public class BookNotFoundException extends LibraryException {

    public BookNotFoundException(String isbn) {
        super("Unknown book: " + isbn);
    }
}
