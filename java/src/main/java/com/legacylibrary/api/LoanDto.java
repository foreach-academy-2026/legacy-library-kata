package com.legacylibrary.api;

import com.legacylibrary.domain.Loan;

import java.time.LocalDate;

public record LoanDto(BookDto book, UserDto user, LocalDate loanDate, LocalDate dueDate) {

    static LoanDto from(Loan loan) {
        return new LoanDto(BookDto.from(loan.getBook()), UserDto.from(loan.getUser()),
                loan.getLoanDate(), loan.getDueDate());
    }
}
