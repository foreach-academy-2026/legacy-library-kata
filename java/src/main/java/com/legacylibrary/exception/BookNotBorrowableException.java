package com.legacylibrary.exception;

public class BookNotBorrowableException extends LibraryException {

    public BookNotBorrowableException(String isbn) {
        super("E-books cannot be borrowed: " + isbn);
    }
}
