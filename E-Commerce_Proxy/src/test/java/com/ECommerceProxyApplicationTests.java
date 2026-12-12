package com;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.proxy.ProductServiceProxy;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ECommerceProxyApplicationTests {

    @Autowired
    private ProductServiceProxy proxy;

    @Test
    void enforcesAuthenticationAndAuthorizationPerRole() {
        proxy.setUserAccess(false, false);
        assertTrue(proxy.viewProduct(101).contains("not authenticated"));
        assertTrue(proxy.purchaseProduct(101).contains("not authenticated"));

        proxy.setUserAccess(true, false);
        assertTrue(proxy.viewProduct(101).contains("Laptop"));
        assertTrue(proxy.viewProductDetails(101).contains("55000.0"));
        assertTrue(proxy.purchaseProduct(101).contains("not authorized"));

        proxy.setUserAccess(true, true);
        assertTrue(proxy.purchaseProduct(102).contains("Purchased Product ID: 102"));
    }

    @Test
    void rejectsInvalidOrUnknownProductIds() {
        proxy.setUserAccess(true, true);
        assertThrows(IllegalArgumentException.class, () -> proxy.viewProduct(0));
        assertThrows(IllegalArgumentException.class, () -> proxy.purchaseProduct(999));
    }
}
