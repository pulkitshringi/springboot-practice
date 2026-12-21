// src/main/java/com/pulkit/learning/controller/OrderController.java
package com.pulkit.learning.controller;

import com.pulkit.learning.model.dto.OrderRequest;
import com.pulkit.learning.model.dto.OrderResponse;
import com.pulkit.learning.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    OrderService orderService;

    // POST /api/orders/place
    @PostMapping("/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse orderResponse = orderService.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

    // GET /api/orders
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return new ResponseEntity<>(orderService.getAllOrderResponses(), HttpStatus.OK);
    }

    // GET /api/orders/ORD1A2B3C4D
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String orderId) {
        return new ResponseEntity<>(orderService.getOrderResponse(orderId), HttpStatus.OK);
    }
}
