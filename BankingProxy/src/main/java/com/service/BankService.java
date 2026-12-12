package com.service;

/**
 * Contract for core banking operations.
 */
public interface BankService {

    void deposit(double amount);

    void withdraw(double amount);

    double getBalance();

    void checkBalance();
}
