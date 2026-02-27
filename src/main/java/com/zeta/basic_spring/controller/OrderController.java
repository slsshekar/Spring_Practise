package com.zeta.basic_spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/order/{id}")
    String getOrders(@PathVariable String id){
        return "success"+id;
    }
    @GetMapping("/order")
    String getOrder(){
        return "success";
    }
}
