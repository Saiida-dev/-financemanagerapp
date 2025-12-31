package com.university.finance.pattern.strategy;

import com.university.finance.service.BankingService;

public interface TransactionStrategy {
    void execute(BankingService service);
}
