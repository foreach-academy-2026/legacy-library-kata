package com.legacylibrary;

public class MaxLoansPolicy implements LoanPolicy {
    private final int maxLoans;

    public MaxLoansPolicy(int maxLoans) {
        this.maxLoans = maxLoans;
    }

    @Override
    public void checkCanBorrow(User user) {
        if (user.getLoans().size() >= maxLoans) {
            throw new LoanRefusedException(user.getType() + " max " + maxLoans + " loans");
        }
    }
}
