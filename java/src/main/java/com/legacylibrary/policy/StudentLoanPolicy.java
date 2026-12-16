package com.legacylibrary.policy;

public class StudentLoanPolicy implements LoanPolicy {

    @Override
    public int maxLoans() {
        return 3;
    }
}
