package com.legacylibrary;

import org.springframework.stereotype.Component;

@Component
public class ConsoleLoanNotifier implements LoanListener {

    @Override
    public void onLoanCreated(Loan loan) {
        System.out.println("Notify: book " + loan.getBook().getTitle() + " was borrowed by " + loan.getUser().getName());
    }
}
