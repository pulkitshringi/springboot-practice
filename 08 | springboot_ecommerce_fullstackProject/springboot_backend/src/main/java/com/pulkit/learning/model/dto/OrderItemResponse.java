// src/main/java/com/pulkit/learning/model/dto/OrderItemResponse.java
package com.pulkit.learning.model.dto;

import java.math.BigDecimal;

public record OrderItemResponse (
    String productName,
    int quantity,
    BigDecimal totalPrice
    ){}
