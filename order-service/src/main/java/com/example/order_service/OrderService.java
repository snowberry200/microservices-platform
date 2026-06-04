package com.example.order_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductClient productClient;
    
    public Order createOrder(Order order) {
        // 1. Call Product Service to get product details
        Product product = productClient.getProduct(order.getProductId());
        
        // 2. Calculate total price
        Double totalPrice = product.getPrice() * order.getQuantity();
        order.setTotalPrice(totalPrice);
        
        // 3. Reserve stock in Product Service
        productClient.reserveStock(order.getProductId(), order.getQuantity());
        
        // 4. Save the order
        order.setStatus("CONFIRMED");
        return orderRepository.save(order);
    }
    
    public Order getOrder(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }
}
