package com.university.finance.service;

import com.university.finance.model.Transaction;
import com.university.finance.pattern.observer.TransactionObserver;

import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    private final List<TransactionObserver> observers = new ArrayList<>();
    public void addObserver(TransactionObserver observer) {
        observers.add(observer);
    }
    public void notify(Transaction transaction) {
        observers.forEach(o -> o.onTransaction(transaction));
    }
}

