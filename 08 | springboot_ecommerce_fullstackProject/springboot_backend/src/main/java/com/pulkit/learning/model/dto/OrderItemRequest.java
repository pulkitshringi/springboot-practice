// src/main/java/com/pulkit/learning/model/dto/OrderItemRequest.java
package com.pulkit.learning.model.dto;


public record OrderItemRequest(
    int productId,
    int quantity
){}
