package com.example.banking.model;

import jakarta.persistence.Entity;

@Entity
public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount() {}

    public SavingsAccount(String accountHolder, double initialBalance, double interestRate) {
        super(accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        balance += balance * (interestRate / 100);
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }
}
