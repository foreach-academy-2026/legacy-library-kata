package com.legacylibrary.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class User {
    private final String name;
    private final UserType type;
    private final List<Loan> loans = new ArrayList<>();

    public User(String name, UserType type) {
        this.name = Objects.requireNonNull(name, "name");
        this.type = Objects.requireNonNull(type, "type");
    }

    public String getName() {
        return name;
    }

    public UserType getType() {
        return type;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public boolean canBorrowAnotherBook() {
        return type.getLoanPolicy().allowsNewLoan(loans.size());
    }

    public boolean hasBorrowed(PaperBook book) {
        return loans.stream().anyMatch(loan -> loan.getBook() == book);
    }

    void addLoan(Loan loan) {
        loans.add(loan);
    }
}
