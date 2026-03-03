package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public Order placeOrder(@RequestParam Long userId,
                            @RequestParam Long addressId,
                            @RequestParam Double totalAmount) {
        return orderService.placeOrder(userId, addressId, totalAmount);
    }
}