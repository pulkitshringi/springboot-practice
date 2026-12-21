// src/main/java/com/pulkit/learning/repository/OrderRepo.java
package com.pulkit.learning.repository;

import com.pulkit.learning.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> { // Long, because Order.id is a Long
    Optional<Order> findByOrderId(String orderId); // finds by the "ORD..." code

}
