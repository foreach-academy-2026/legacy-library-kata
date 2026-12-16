package com.legacylibrary.exception;

public class UserNotFoundException extends LibraryException {

    public UserNotFoundException(String name) {
        super("Unknown user: " + name);
    }
}
