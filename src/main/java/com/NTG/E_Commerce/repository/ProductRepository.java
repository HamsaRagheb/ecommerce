package com.NTG.E_Commerce.repository;

import com.NTG.E_Commerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findAllProductByCategoryId(int catId);

    List<Product> findByNameContainingIgnoreCase(String name); // Ignore case sensitivity

}
