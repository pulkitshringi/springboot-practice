// src/main/java/com/pulkit/learning/model/OrderItem.java
package com.pulkit.learning.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;


@Entity
@Data // adds getter, setters, toString()
@NoArgsConstructor
@AllArgsConstructor
@Builder // to add values in constructor faster.
public class OrderItem {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    @ManyToOne // as one Order request can have many order items
    private Products product;
    private int quantity;
    private BigDecimal totalPrice;
    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude          // Order prints its items, items print their Order... -> StackOverflowError
    @EqualsAndHashCode.Exclude // same loop for equals()/hashCode()
    private Order order;
}
