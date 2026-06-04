package com.example.order_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductClient {
    
    @Autowired
    private RestTemplate restTemplate;
    
    private final String PRODUCT_SERVICE_URL = "http://localhost:8081/api/products";
    
    public Product getProduct(Long id) {
        String url = PRODUCT_SERVICE_URL + "/" + id;
        return restTemplate.getForObject(url, Product.class);
    }
    
    public void reserveStock(Long productId, Integer quantity) {
        String url = PRODUCT_SERVICE_URL + "/" + productId + "/reserve?quantity=" + quantity;
        restTemplate.postForObject(url, null, Void.class);
    }
}
