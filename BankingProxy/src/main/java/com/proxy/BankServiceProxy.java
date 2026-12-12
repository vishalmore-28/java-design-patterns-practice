package com.proxy;

import com.service.BankService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Protection proxy for BankService enforcing positive amounts and sufficient balance
 * without coupling to concrete implementations.
 */
@Primary
@Component("bankServiceProxy")
public class BankServiceProxy implements BankService {

    private final BankService target;
    private int approvedOperations;
    private int blockedOperations;

    public BankServiceProxy(@Qualifier("bankServiceImpl") BankService target) {
        this.target = target;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            blockedOperations++;
            System.out.println("[PROXY BLOCKED] Invalid deposit amount: " + amount);
            return;
        }
        approvedOperations++;
        target.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            blockedOperations++;
            System.out.println("[PROXY BLOCKED] Invalid withdrawal amount: " + amount);
            return;
        }
        if (target.getBalance() < amount) {
            blockedOperations++;
            System.out.println("[PROXY BLOCKED] Insufficient balance for withdrawal: " + amount
                    + " (available: " + target.getBalance() + ")");
            return;
        }
        approvedOperations++;
        target.withdraw(amount);
    }

    @Override
    public double getBalance() {
        return target.getBalance();
    }

    @Override
    public void checkBalance() {
        target.checkBalance();
    }

    public int getApprovedOperations() {
        return approvedOperations;
    }

    public int getBlockedOperations() {
        return blockedOperations;
    }
}
