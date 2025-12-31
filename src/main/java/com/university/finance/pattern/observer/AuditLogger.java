package com.university.finance.pattern.observer;

import com.university.finance.model.Transaction;
import com.university.finance.pattern.singleton.ConfigurationManager;

public class AuditLogger implements TransactionObserver {
    private final ConfigurationManager config = ConfigurationManager.getInstance();
    @Override
    public void onTransaction(Transaction transaction) {
        if ("PRODUCTION".equals(config.getEnvironment())) {
            System.out.println("{AUDIT} " + transaction);
        }
    }
}

