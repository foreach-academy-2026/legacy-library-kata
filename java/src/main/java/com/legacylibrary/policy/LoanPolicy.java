package com.legacylibrary.policy;

public interface LoanPolicy {

    int maxLoans();

    default boolean allowsNewLoan(int currentLoans) {
        return currentLoans < maxLoans();
    }
}
