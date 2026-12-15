package com.legacylibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    private final String name;
    private final String type; // STUDENT, TEACHER, LIBRARIAN, etc.
    private final List<Loan> loans = new ArrayList<>();

    public User(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() { return name; }
    public String getType() { return type; }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }
}
