// src/main/java/com/pulkit/learning/model/Products.java
package com.pulkit.learning.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data // adds getter, setters, toString()
@NoArgsConstructor
@AllArgsConstructor
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id generated automatically.
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private Date releaseDate;
    private boolean productAvailable;
    private int stockQuantity;

    // ---- image, stored as binary in the database ----
    private String imageName;   // original file name, e.g. "iphone.jpg"
    private String imageType;   // MIME type, e.g. "image/jpeg" (sent back as Content-Type)

    @Lob
    @Column(columnDefinition = "LONGBLOB") // up to 4GB; default BLOB is only 64KB
    @JsonIgnore // keep raw bytes out of the JSON; served by GET /api/product/{id}/image
    private byte[] imageData;
}
