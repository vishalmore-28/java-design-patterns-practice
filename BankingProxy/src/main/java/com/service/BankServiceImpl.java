package com.service;

import org.springframework.stereotype.Service;

@Service("bankServiceImpl")
public class BankServiceImpl implements BankService {

    private double balance = 10000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount + " | New Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Amount withdrawn: " + amount + " | New Balance: " + balance);
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}
