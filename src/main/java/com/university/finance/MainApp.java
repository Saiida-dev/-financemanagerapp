package com.university.finance;

import com.university.finance.pattern.factory.AccountFactory;
import com.university.finance.pattern.observer.AuditLogger;
import com.university.finance.pattern.observer.NotificationService;
import com.university.finance.service.BankingService;
import com.university.finance.service.TransactionService;

public class MainApp {
    public static void main(String[] args) {
        TransactionService transactionService = new TransactionService();
        transactionService.addObserver(new AuditLogger());
        transactionService.addObserver(new NotificationService());
        BankingService bankingService = new BankingService(transactionService);
        bankingService.addAccount(AccountFactory.create("user-1", 3000));
        bankingService.addAccount(AccountFactory.create("user-2", 1500));
        bankingService.deposit("user-1", 600);
        bankingService.transfer("user-1", "user-2", 450);
        System.out.println("Solde user-1: " + bankingService.getBalance("user-1"));
        System.out.println("Solde user-2: " + bankingService.getBalance("user-2"));
    }
}
