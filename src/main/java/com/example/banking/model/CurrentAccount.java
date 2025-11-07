package com.example.banking.model;

import jakarta.persistence.Entity;

@Entity
public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount() {}

    public CurrentAccount(String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if(amount <= balance + overdraftLimit) balance -= amount;
    }

    public double getOverdraftLimit() { return overdraftLimit; }
    public void setOverdraftLimit(double overdraftLimit) { this.overdraftLimit = overdraftLimit; }
}
