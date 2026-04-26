package com.pearl.hein.springproj2.controllers;

import com.pearl.hein.springproj2.dto.input.OrderCreateInput;
import com.pearl.hein.springproj2.exceptions.NoRecordFoundException;
import com.pearl.hein.springproj2.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<Long> createOrder(@RequestBody OrderCreateInput orderCreateInput) throws NoRecordFoundException {
        return ResponseEntity.ok(orderService.createOrder(orderCreateInput));
    }

    // update OrderStatus

    // GetOrderList By Customer Id


}
