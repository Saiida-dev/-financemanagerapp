package com.university.finance.pattern.factory;

import com.university.finance.model.Account;

public class AccountFactory {
    public static Account create(String owner, double initialBalance) {
        if(initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance can't be negative");
        }
        return new Account(owner, initialBalance);
    }
}

