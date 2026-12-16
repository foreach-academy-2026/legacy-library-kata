package com.legacylibrary.policy;

public class GuestLoanPolicy implements LoanPolicy {

    @Override
    public int maxLoans() {
        return 1;
    }
}
