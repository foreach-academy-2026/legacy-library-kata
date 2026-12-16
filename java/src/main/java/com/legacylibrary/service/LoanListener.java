package com.legacylibrary.service;

import com.legacylibrary.domain.Loan;

/** Observer : prévenu à chaque nouvel emprunt. */
public interface LoanListener {
    void onBookBorrowed(Loan loan);
}
