package com.example.product_service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        ProductDTO product1 = new ProductDTO(null, "Laptop", 999.99, 10);
        ProductDTO product2 = new ProductDTO(null, "Mouse", 29.99, 50);
        ProductDTO product3 = new ProductDTO(null, "Keyboard", 79.99, 30);

        productService.createProduct(product1);
        productService.createProduct(product2);
        productService.createProduct(product3);

        System.out.println("✅ Test data loaded into Product Service");
    }
}