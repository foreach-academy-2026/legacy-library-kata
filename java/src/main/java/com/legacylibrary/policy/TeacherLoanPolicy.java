package com.legacylibrary.policy;

public class TeacherLoanPolicy implements LoanPolicy {

    @Override
    public int maxLoans() {
        return 5;
    }
}
