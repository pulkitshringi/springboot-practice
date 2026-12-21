// src/main/java/com/pulkit/learning/model/dto/OrderResponse.java
package com.pulkit.learning.model.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse (
    String orderId,
    String customerName,
    String email,
    String status,
    LocalDate orderDate,
    List<OrderItemResponse> items
        ){}
