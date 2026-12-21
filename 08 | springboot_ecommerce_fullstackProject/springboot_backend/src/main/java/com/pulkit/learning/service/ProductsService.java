// src/main/java/com/pulkit/learning/service/ProductsService.java
package com.pulkit.learning.service;

import com.pulkit.learning.model.Products;
import com.pulkit.learning.repository.ProductsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductsService {
    @Autowired
    ProductsRepo repo;

    public List<Products> getAllProducts() {
        return repo.findAll(); // coming from Spring Data JPA
    }

    public void loadDummyData() throws IOException {
        // id = 0 -> database generates it (IDENTITY)
        // images live in src/main/resources/dummy-images and are saved as binary, like an upload
        List<Products> products = List.of(
                new Products(0, "iPhone 15", "6.1-inch display, A16 Bionic chip, 48MP camera",
                        "Apple", new BigDecimal("79999.00"), "Mobile",
                        java.sql.Date.valueOf("2023-09-22"), true, 25,
                        "iphone.svg", "image/svg+xml", readDummyImage("iphone.svg")),
                new Products(0, "Galaxy Book3", "14-inch AMOLED laptop, Intel i7, 16GB RAM",
                        "Samsung", new BigDecimal("114990.00"), "Laptop",
                        java.sql.Date.valueOf("2023-02-01"), true, 10,
                        "laptop.svg", "image/svg+xml", readDummyImage("laptop.svg")),
                new Products(0, "WH-1000XM5", "Wireless noise-cancelling headphones, 30h battery",
                        "Sony", new BigDecimal("29990.00"), "Headphone",
                        java.sql.Date.valueOf("2022-05-20"), false, 0,
                        "headphones.svg", "image/svg+xml", readDummyImage("headphones.svg"))
        );

        for (Products p : products) {
            // already in the DB? reuse its id so it gets updated (adds the image) instead of duplicated
            repo.findFirstByName(p.getName()).ifPresent(existing -> p.setId(existing.getId()));
            repo.save(p);
        }
    }

    private byte[] readDummyImage(String fileName) throws IOException {
        return new ClassPathResource("dummy-images/" + fileName).getContentAsByteArray();
    }

    public Products getProduct(int id) {
        return repo.findById(id).orElse(new Products());
    }

    // save product + its image (image bytes go into the imageData column)
    public Products addProduct(Products product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);
    }

    // update product; replace the image only if a new one was sent
    public Products updateProduct(int id, Products product, MultipartFile imageFile) throws IOException {
        Products existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        product.setId(id);
        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        } else { // keep the old image
            product.setImageName(existing.getImageName());
            product.setImageType(existing.getImageType());
            product.setImageData(existing.getImageData());
        }
        return repo.save(product);
    }

    // products whose name, description, brand or category contains the keyword
    public List<Products> searchProducts(String keyword) {
        return repo.searchProducts(keyword.trim());
    }

    // returns false if there was no product with this id
    public boolean deleteProduct(int id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id); // image is in the same row, so it is deleted too
        return true;
    }
}
