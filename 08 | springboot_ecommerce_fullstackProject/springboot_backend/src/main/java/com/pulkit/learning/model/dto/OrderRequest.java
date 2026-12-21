// src/main/java/com/pulkit/learning/model/dto/OrderRequest.java
package com.pulkit.learning.model.dto;

import java.util.List;

public record OrderRequest (
    String customerName,
    String email,
    List<OrderItemRequest> items
){}
