package com.example.demo;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    private static final String ADDRESS_URL = "http://ADDRESS-SERVICE/api/address/";

    public Order placeOrder(Long userId, Long addressId, Double totalAmount) {
        AddressDTO address = restTemplate.getForObject(ADDRESS_URL + addressId, AddressDTO.class);

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        // Use Address fields for snapshot
        order.setState(address.getStreet());
        order.setCity(address.getCity());
        order.setState(address.getState());
        order.setPincode(address.getZipCode());

        return orderRepository.save(order);
    }
}