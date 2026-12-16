package com.legacylibrary.domain;

import com.legacylibrary.policy.GuestLoanPolicy;
import com.legacylibrary.policy.LibrarianLoanPolicy;
import com.legacylibrary.policy.LoanPolicy;
import com.legacylibrary.policy.StudentLoanPolicy;
import com.legacylibrary.policy.TeacherLoanPolicy;

public enum UserType {
    STUDENT(new StudentLoanPolicy()),
    TEACHER(new TeacherLoanPolicy()),
    LIBRARIAN(new LibrarianLoanPolicy()),
    GUEST(new GuestLoanPolicy());

    private final LoanPolicy loanPolicy;

    UserType(LoanPolicy loanPolicy) {
        this.loanPolicy = loanPolicy;
    }

    public LoanPolicy getLoanPolicy() {
        return loanPolicy;
    }
}
