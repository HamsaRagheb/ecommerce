package com.NTG.E_Commerce.service;

import com.NTG.E_Commerce.model.Category;
import com.NTG.E_Commerce.model.Product;
import com.NTG.E_Commerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    //add product
    public void addProduct(Product product){
        productRepository.save(product);
    }

    //get all product
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    //get product by id
    public Product getProductById(long id){
        return productRepository.findById(id).orElse(null);
    }

    //delete by id
    public void deleteById(long id){
        productRepository.deleteById(id);
    }

    //get all product of specific category
    public List<Product> getProductsByCategoryId(int catId){
        return productRepository.findAllProductByCategoryId(catId);
    }

    public List<Product> searchProductsByName(String query) {
        return productRepository.findByNameContainingIgnoreCase(query);
    }


}
