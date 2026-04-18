package com.NTG.E_Commerce.service;


import com.NTG.E_Commerce.model.Category;
import com.NTG.E_Commerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    //add category
    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    //get all categories
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    //get category by id
    public Category getCategoryById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }


    //delete category by id
    public void deleteById(int id){
        categoryRepository.deleteById(id);
    }

    public List<Category> searchCategoriesByName(String query) {
        return categoryRepository.findByNameContainingIgnoreCase(query);
    }
}
