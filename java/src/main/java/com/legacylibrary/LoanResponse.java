package com.legacylibrary;

import java.time.LocalDate;

public record LoanResponse(BookResponse book, UserResponse user, LocalDate loanDate, LocalDate dueDate) {

    public static LoanResponse from(Loan loan) {
        return new LoanResponse(
                BookResponse.from(loan.getBook()),
                UserResponse.from(loan.getUser()),
                loan.getLoanDate(),
                loan.getDueDate());
    }
}
