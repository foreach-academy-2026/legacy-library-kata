package com.legacylibrary.policy;

public class LibrarianLoanPolicy implements LoanPolicy {

    @Override
    public int maxLoans() {
        return 10;
    }
}
