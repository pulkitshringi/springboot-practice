// src/main/java/com/pulkit/learning/repository/ProductsRepo.java
package com.pulkit.learning.repository;

import com.pulkit.learning.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductsRepo extends JpaRepository<Products, Integer>{
    // Spring Data builds the query from the method name: ... WHERE name = ? LIMIT 1
    Optional<Products> findFirstByName(String name);

    // JPQL (uses the class and field names, not table/column names).
    // Case-insensitive "contains" match on name, description, brand or category.
    @Query("SELECT p FROM Products p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Products> searchProducts(@Param("keyword") String keyword);
}




