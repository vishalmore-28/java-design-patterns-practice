package com;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.proxy.BankServiceProxy;
import com.service.BankService;
import com.service.BankServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BankingProxyApplicationTests {

    @Autowired
    private BankService bankService;

    @Test
    void injectsPrimaryProxyAndEnforcesValidationRules() {
        BankServiceImpl real = new BankServiceImpl();
        BankServiceProxy proxy = new BankServiceProxy(real);

        assertEquals(10000.0, proxy.getBalance());
        proxy.deposit(5000);
        assertEquals(15000.0, proxy.getBalance());

        proxy.withdraw(3000);
        assertEquals(12000.0, proxy.getBalance());

        proxy.withdraw(20000);
        proxy.deposit(-500);
        proxy.withdraw(-100);

        assertEquals(12000.0, proxy.getBalance());
        assertEquals(2, proxy.getApprovedOperations());
        assertEquals(3, proxy.getBlockedOperations());
        assertEquals(BankServiceProxy.class, bankService.getClass());
    }
}
