package com.NTG.E_Commerce.controller;

import com.NTG.E_Commerce.DTO.ProductDataTransfer;
import com.NTG.E_Commerce.model.Admin;
import com.NTG.E_Commerce.model.Category;
import com.NTG.E_Commerce.model.Product;
import com.NTG.E_Commerce.service.AdminService;
import com.NTG.E_Commerce.service.CategoryService;
import com.NTG.E_Commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private AdminService adminService;

    public static String uploadDir = System.getProperty("user.dir")+"/src/main/resources/static/productImages";

    @GetMapping("/admin")
    public String admin()
    {
        return "login";
    }

    @RequestMapping("/register")
    public String register(String email, String password, String confirmPassword) {
        if (password != null && confirmPassword != null) {
            if (!password.equals(confirmPassword)) {
                // Return with an error parameter to show the error message on the registration page
                return "redirect:/register?error=true"; // Adjust this if you want to handle errors differently
            }

            Admin newAdmin = new Admin();
            newAdmin.setEmail(email);
            newAdmin.setPassword(password);
            adminService.addAdmin(newAdmin);
            return "redirect:/login";
        }
        return "register";
    }


    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/login")
    public String checkLogin(@RequestParam("email") String email,
                             @RequestParam("password") String password,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        List<Admin> admins = adminService.getAllAdmins();

        for (Admin admin : admins) {
            if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
                model.addAttribute("userobject", admin);
                return "admin"; // Redirect to admin page upon successful login
            }
        }

        // Add error parameter when login fails
        redirectAttributes.addFlashAttribute("error", "Invalid email or password");
        return "redirect:/login"; // Redirect back to the login page
    }

    @GetMapping("/admin/categories")
    public String categoryPage(Model model){
        List<Category> list = categoryService.getAllCategories();
        model.addAttribute("categories",list);
        return "categories";
    }

    @GetMapping("/admin/categories/add")
    public String AddCategory(Model model){
        Category newCategory = new Category();
        model.addAttribute("category",newCategory);
        return "addCategory";
    }

    @PostMapping("/admin/categories/add")
    public String addCategory(@ModelAttribute("category") Category category){
        categoryService.addCategory(category);
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin/categories/delete/{id}")
    public String deleteCategoryById(@PathVariable int id){
        categoryService.deleteById(id);
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin/categories/update/{id}")
    public String updateCategory(@PathVariable int id, Model model){
        Category updatedCategory = categoryService.getCategoryById(id);
        if (updatedCategory != null){
            model.addAttribute("category",updatedCategory);
            return "addCategory";
        }
        else
            return "error";
    }

    @GetMapping("/admin/products")
    public String productsPage(Model model){
        List<Product> list = productService.getAllProducts();
        model.addAttribute("products",list);
        return "products";
    }

    @GetMapping("/admin/products/add")
    public String AddProduct(Model model) {

        ProductDataTransfer p = new ProductDataTransfer();
        model.addAttribute("productDTO", p);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "addProduct";

    }

    @PostMapping("/admin/products/add")
    public String postAddproduct(@ModelAttribute("productDTO") ProductDataTransfer p,
                                 @RequestParam("productImage") MultipartFile file, @RequestParam("imgName") String imgName)
            throws IOException {
        Product pro = new Product();
        pro.setId(p.getId());
        pro.setName(p.getName());
        pro.setPrice(p.getPrice());
        pro.setDescription(p.getDescription());
        pro.setWeight(p.getWeight());
        pro.setCategory(categoryService.getCategoryById(p.getCategoryId()));
        String imageUUID;
        if (!file.isEmpty()) {
            imageUUID = file.getOriginalFilename();
            Path path = Paths.get(uploadDir, imageUUID);
            Files.write(path, file.getBytes());
        } else {
            imageUUID = imgName;
        }
        pro.setImageName(imageUUID);
        productService.addProduct(pro);
        return "redirect:/admin/products";

    }

    @GetMapping("/admin/product/delete/{id}")
    public String deleteProduct(@PathVariable("id") long id){
        productService.deleteById(id);
        return "redirect:/admin/products";
    }

    @GetMapping("/admin/product/update/{id}")
    public String updateProduct(@PathVariable("id") long id, Model model) {
        Product pro = productService.getProductById(id);
        ProductDataTransfer pdt = new ProductDataTransfer();
        pdt.setId(pro.getId());
        pdt.setName(pro.getName());
        pdt.setPrice(pro.getPrice());
        pdt.setWeight(pro.getWeight());
        pdt.setDescription(pro.getDescription());
        pdt.setCategoryId(pro.getCategory().getId());
        pdt.setImageName(pro.getImageName());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("productDTO", pdt);
        return "addProduct";

    }

//    @PostMapping("/admin/product/update/{id}")
//    public String postUpdateProduct(@PathVariable("id") long id,
//                                    @ModelAttribute("productDTO") ProductDataTransfer productDTO,
//                                    @RequestParam("productImage") MultipartFile file) {
//
//        // Fetch the existing product from the database
//        Product existingProduct = productService.getProductById(id);
//
//        // Check if a new image has been uploaded
//        if (!file.isEmpty()) {
//            // Save the new image and update the product's image field
//            String newImageName = file.getOriginalFilename();
//            // Add your logic here to save the file (e.g., save to file system or database)
//            productDTO.setImageName(newImageName);
//        } else {
//            // No new image uploaded, retain the old image
//            productDTO.setImageName(existingProduct.getImageName());
//        }
//
//        // Map the DTO back to the Product entity and save it
//        existingProduct.setName(productDTO.getName());
//        existingProduct.setDescription(productDTO.getDescription());
//        existingProduct.setPrice(productDTO.getPrice());
//        existingProduct.setWeight(productDTO.getWeight());
//        existingProduct.setImageName(productDTO.getImageName());
//        existingProduct.setCategory(categoryService.getCategoryById(productDTO.getCategoryId()));
//
//        productService.addProduct(existingProduct);
//
//        return "redirect:/admin/products";
//    }

}
