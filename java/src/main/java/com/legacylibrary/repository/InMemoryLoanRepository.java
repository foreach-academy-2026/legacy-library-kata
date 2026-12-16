package com.legacylibrary.repository;

import com.legacylibrary.domain.Loan;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryLoanRepository implements LoanRepository {
    private final List<Loan> loans = new ArrayList<>();

    @Override
    public List<Loan> findAll() {
        return List.copyOf(loans);
    }

    @Override
    public void save(Loan loan) {
        loans.add(loan);
    }

    public void clear() {
        loans.clear();
    }
}
