package com.service;

import com.model.Product;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service("productServiceImpl")
public class ProductServiceImpl implements ProductService {

    private static final Map<Integer, Product> CATALOG = Map.of(
            101, new Product(101, "Laptop", 55000.0),
            102, new Product(102, "Smartphone", 32000.0),
            103, new Product(103, "Headphones", 4500.0)
    );

    @Override
    public String viewProduct(int productId) {
        Product product = findProduct(productId);
        String msg = "Viewing Product ID: " + product.id() + " (" + product.name() + ")";
        System.out.println(msg);
        return msg;
    }

    @Override
    public String viewProductDetails(int productId) {
        Product product = findProduct(productId);
        String msg = "Product Details -> ID: " + product.id()
                + ", Name: " + product.name() + ", Price: Rs. " + product.price();
        System.out.println(msg);
        return msg;
    }

    @Override
    public String purchaseProduct(int productId) {
        Product product = findProduct(productId);
        String msg = "Purchased Product ID: " + product.id()
                + " (" + product.name() + ") for Rs. " + product.price();
        System.out.println(msg);
        return msg;
    }

    private Product findProduct(int productId) {
        if (productId <= 0) {
            throw new IllegalArgumentException("productId must be greater than zero");
        }
        Product product = CATALOG.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product not found for ID: " + productId);
        }
        return product;
    }
}
