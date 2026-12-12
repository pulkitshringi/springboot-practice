package com.pulkit.learning.repository;

import com.pulkit.learning.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface ProductsRepo extends JpaRepository<Products, Integer>{
}
