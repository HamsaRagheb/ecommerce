package com.NTG.E_Commerce.repository;


import com.NTG.E_Commerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
    List<Category> findByNameContainingIgnoreCase(String name);
}
