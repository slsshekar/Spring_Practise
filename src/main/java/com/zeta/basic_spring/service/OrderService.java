package com.zeta.basic_spring.service;

import com.zeta.basic_spring.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    OrderRepository repository;
    public void saveOrder(){
        repository.saveOrder();
        System.out.println("order saved");

    }
}
