package com.runner;

import com.service.BankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BankRunner implements CommandLineRunner {

    private final BankService bankService;

    public BankRunner(BankService bankService) {
        this.bankService = bankService;
    }

    @Override
    public void run(String... args) {
        System.out.println("===== BANKING PROXY APPLICATION =====");
        bankService.checkBalance();

        System.out.println("--- Deposit 5000 ---");
        bankService.deposit(5000);

        System.out.println("--- Withdraw 3000 ---");
        bankService.withdraw(3000);

        System.out.println("--- Insufficient Balance (20000) ---");
        bankService.withdraw(20000);

        System.out.println("--- Invalid Deposit (-500) ---");
        bankService.deposit(-500);

        System.out.println("--- Invalid Withdrawal (-1000) ---");
        bankService.withdraw(-1000);

        System.out.println("--- Final Balance ---");
        bankService.checkBalance();
    }
}
