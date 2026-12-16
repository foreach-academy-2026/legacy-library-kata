package com.legacylibrary.exception;

public class LoanLimitExceededException extends LibraryException {

    public LoanLimitExceededException(String userName, int maxLoans) {
        super(userName + " has reached the limit of " + maxLoans + " loans");
    }
}
