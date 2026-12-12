package com.pulkit.learning.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Data // adds getter, setters, toString()
@Entity
public class Products {
    @Id
    int productId;
    String productName;
}
