package com.eCommerce.storeFront.controller;

import com.eCommerce.storeFront.model.Category;
import com.eCommerce.storeFront.model.Products;
import com.eCommerce.storeFront.service.ProductCatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductsController {
    private ProductCatService productCatService;

    public ProductsController(ProductCatService productCatService) {
        this.productCatService = productCatService;
    }

    @GetMapping
    public List<Products> getAllProducts(){
        return productCatService.getAllProducts();
    }

    @GetMapping("/category/{categoryId}")
    public List<Products> getProductByCategory(@PathVariable Long categoryId){
        return productCatService.getProductsByCategoryId(categoryId);
    }
}
