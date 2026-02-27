package com.zeta.basic_spring.repository;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public void saveOrder(){
        System.out.println("Order saved");
    }
}
