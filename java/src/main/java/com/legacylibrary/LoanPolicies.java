package com.legacylibrary;

import java.util.Map;

public final class LoanPolicies {
    // Users of an unknown type have no limit, as in the legacy code
    private static final LoanPolicy NO_LIMIT = user -> { };

    private static final Map<String, LoanPolicy> POLICIES_BY_USER_TYPE = Map.of(
            "STUDENT", new MaxLoansPolicy(3),
            "TEACHER", new MaxLoansPolicy(5),
            "LIBRARIAN", new MaxLoansPolicy(10),
            "GUEST", new MaxLoansPolicy(1)
    );

    private LoanPolicies() {
    }

    public static LoanPolicy forUserType(String userType) {
        return POLICIES_BY_USER_TYPE.getOrDefault(userType, NO_LIMIT);
    }
}
