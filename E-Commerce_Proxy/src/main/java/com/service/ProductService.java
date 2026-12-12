package com.service;

/**
 * Contract for e-commerce product browsing and purchasing.
 */
public interface ProductService {

    String viewProduct(int productId);

    String viewProductDetails(int productId);

    String purchaseProduct(int productId);
}
