package com.legacylibrary;

public class LoanRefusedException extends RuntimeException {
    public LoanRefusedException(String message) {
        super(message);
    }
}
