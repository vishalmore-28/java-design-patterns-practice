package com.proxy;

import com.service.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Security Protection Proxy guarding product views and purchases based on
 * authentication and purchase authorization.
 */
@Primary
@Component("productServiceProxy")
public class ProductServiceProxy implements ProductService {

    private final ProductService productService;
    private boolean authenticated;
    private boolean authorized;

    public ProductServiceProxy(@Qualifier("productServiceImpl") ProductService productService) {
        this.productService = productService;
    }

    public void setUserAccess(boolean authenticated, boolean authorized) {
        this.authenticated = authenticated;
        this.authorized = authorized;
    }

    @Override
    public String viewProduct(int productId) {
        if (!authenticated) {
            return deny("Access Denied: User is not authenticated.");
        }
        return productService.viewProduct(productId);
    }

    @Override
    public String viewProductDetails(int productId) {
        if (!authenticated) {
            return deny("Access Denied: User is not authenticated.");
        }
        return productService.viewProductDetails(productId);
    }

    @Override
    public String purchaseProduct(int productId) {
        if (!authenticated) {
            return deny("Access Denied: User is not authenticated.");
        }
        if (!authorized) {
            return deny("Access Denied: User is not authorized to purchase.");
        }
        return productService.purchaseProduct(productId);
    }

    private String deny(String message) {
        System.out.println(message);
        return message;
    }
}
