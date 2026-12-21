// src/main/java/com/pulkit/learning/service/OrderService.java
package com.pulkit.learning.service;

import com.pulkit.learning.model.Order;
import com.pulkit.learning.model.OrderItem;
import com.pulkit.learning.model.Products;
import com.pulkit.learning.model.dto.OrderItemRequest;
import com.pulkit.learning.model.dto.OrderItemResponse;
import com.pulkit.learning.model.dto.OrderRequest;
import com.pulkit.learning.model.dto.OrderResponse;
import com.pulkit.learning.repository.OrderRepo;
import com.pulkit.learning.repository.ProductsRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    private final ProductsRepo productsRepo;
    private final OrderRepo orderRepo;

    public OrderService(ProductsRepo productsRepo, OrderRepo orderRepo) {
        this.productsRepo = productsRepo;
        this.orderRepo = orderRepo;
    }

    @Transactional // if anything fails, nothing is saved
    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        String randomId = "ORD" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        order.setOrderId(randomId);
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemReq : orderRequest.items()) {
            // find the product and reduce its stock
            Products product = productsRepo.findById(itemReq.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            product.setStockQuantity(product.getStockQuantity() - itemReq.quantity());
            productsRepo.save(product);

            // one row in the order_item table
            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemReq.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
                    .order(order)
                    .build();
            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);
        Order savedOrder = orderRepo.save(order); // also saves the order items (CascadeType.ALL)
        return toResponse(savedOrder);
    }

    @Transactional(readOnly = true) // keeps the DB session open while order items are loaded
    public List<OrderResponse> getAllOrderResponses() {
        List<OrderResponse> responses = new ArrayList<>();
        for (Order order : orderRepo.findAll()) {
            responses.add(toResponse(order));
        }
        return responses;
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderResponse(String orderId) {
        Order order = orderRepo.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return toResponse(order);
    }

    // turn an Order (database entity) into an OrderResponse (what we send as JSON)
    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            items.add(new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()));
        }

        return new OrderResponse(
                order.getOrderId(),
                order.getCustomerName(),
                order.getEmail(),
                order.getStatus(),
                order.getOrderDate(),
                items);
    }
}
