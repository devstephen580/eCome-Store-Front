package com.eCommerce.storeFront.service;

import com.eCommerce.storeFront.model.Category;
import com.eCommerce.storeFront.model.Products;
import com.eCommerce.storeFront.repo.CategoryRepo;
import com.eCommerce.storeFront.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductCatService {
    private CategoryRepo categoryRepo;
    private ProductRepository productRepository;

    public ProductCatService(CategoryRepo categoryRepo, ProductRepository productRepository) {
        this.categoryRepo = categoryRepo;
        this.productRepository = productRepository;
    }

    public List<Category> getAllCategories(){
        return categoryRepo.findAll();
    }

//    public Category getCategoryById(Long id){
//        return categoryRepo.findByCategoryId(id);
//    }

    public List<Products> getAllProducts(){
        return productRepository.findAll();
    }

    public List<Products> getProductsByCategoryId(Long id){
        return productRepository.findByCategoryId(id);
    }
}