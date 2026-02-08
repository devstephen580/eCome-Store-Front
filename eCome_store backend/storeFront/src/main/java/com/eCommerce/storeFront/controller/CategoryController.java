package com.eCommerce.storeFront.controller;

import com.eCommerce.storeFront.model.Category;
import com.eCommerce.storeFront.service.ProductCatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin(origins = "*")
public class CategoryController {
    private ProductCatService productCatService;

    public CategoryController(ProductCatService productCatService) {
        this.productCatService = productCatService;
    }

    //Get category
    @GetMapping
    public List<Category> getCategory(){
        return productCatService.getAllCategories();
    }

//    @GetMapping("/categoryId")
//    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId){
//        Category categoryById = productCatService.getCategoryById(categoryId);
//        return ResponseEntity.ok(categoryById);
//    }
}
