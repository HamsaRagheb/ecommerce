package com.NTG.E_Commerce.controller;

import com.NTG.E_Commerce.model.Category;
import com.NTG.E_Commerce.model.Product;
import com.NTG.E_Commerce.service.CategoryService;
import com.NTG.E_Commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class PageController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/shop")
    public String shop(Model model){
        model.addAttribute("categories",categoryService.getAllCategories());
        model.addAttribute("products",productService.getAllProducts());
        return "shop";
    }

    @GetMapping("/shop/category/{id}")
    public String shopByCategory(Model model,@PathVariable("id") int id){
        model.addAttribute("categories",categoryService.getCategoryById(id));
        model.addAttribute("products",productService.getProductsByCategoryId(id));
        return "shop";
    }

    @GetMapping("/shop/viewProduct/{id}")
    public String viewProduct(Model model,@PathVariable ("id") int id){
        model.addAttribute("product",productService.getProductById(id));
        return "viewProduct";
    }

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, Model model) {
        // Perform the search for products and categories
        List<Product> products = productService.searchProductsByName(query);
        List<Category> categories = categoryService.searchCategoriesByName(query);

        // Pass results to the model
        model.addAttribute("query", query);
        model.addAttribute("products", products);
        model.addAttribute("categories", categories);

        // Return the view name for search results
        return "searchPage";  // Ensure you have this view template
    }




}
