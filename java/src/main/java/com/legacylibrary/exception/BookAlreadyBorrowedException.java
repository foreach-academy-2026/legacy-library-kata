package com.legacylibrary.exception;

public class BookAlreadyBorrowedException extends LibraryException {

    public BookAlreadyBorrowedException(String isbn) {
        super("Book already borrowed: " + isbn);
    }
}
