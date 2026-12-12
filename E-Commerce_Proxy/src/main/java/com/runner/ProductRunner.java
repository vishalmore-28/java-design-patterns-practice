package com.runner;

import com.proxy.ProductServiceProxy;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProductRunner implements CommandLineRunner {

    private final ProductServiceProxy productService;

    public ProductRunner(ProductServiceProxy productService) {
        this.productService = productService;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== E-COMMERCE PROTECTION PROXY ===");

        System.out.println("--- Guest User ---");
        productService.setUserAccess(false, false);
        productService.viewProduct(101);
        productService.purchaseProduct(101);

        System.out.println("--- Authenticated User (Read-Only) ---");
        productService.setUserAccess(true, false);
        productService.viewProduct(101);
        productService.viewProductDetails(101);
        productService.purchaseProduct(101);

        System.out.println("--- Authorized User (Full Access) ---");
        productService.setUserAccess(true, true);
        productService.viewProduct(102);
        productService.viewProductDetails(102);
        productService.purchaseProduct(102);
    }
}
