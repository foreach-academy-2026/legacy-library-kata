package com.legacylibrary.repository;

import com.legacylibrary.domain.Loan;

import java.util.List;

public interface LoanRepository {
    List<Loan> findAll();

    void save(Loan loan);
}
