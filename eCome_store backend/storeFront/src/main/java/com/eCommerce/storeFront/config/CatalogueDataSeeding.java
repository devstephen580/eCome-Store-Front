package com.eCommerce.storeFront.config;

import com.eCommerce.storeFront.model.Category;
import com.eCommerce.storeFront.model.Products;
import com.eCommerce.storeFront.repo.CategoryRepo;
import com.eCommerce.storeFront.repo.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
@Component
public class CatalogueDataSeeding implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final CategoryRepo categoryRepo;

    public CatalogueDataSeeding(ProductRepository productRepository, CategoryRepo categoryRepo) {
        this.productRepository = productRepository;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.deleteAll();
        categoryRepo.deleteAll();

        //Create Categories
        Category electronics = new Category();
        electronics.setName("Electronics");

        Category clothing = new Category();
        clothing.setName("Clothing");

        Category building = new Category();
        building.setName("Building");

        Category health = new Category();
        health.setName("Health");
        categoryRepo.saveAll(Arrays.asList(electronics, clothing, building, health));

        //Crete products
        Products phone = new Products();
        phone.setName("Xiaomi");
        phone.setDescription("Xiaomi 17 Pro Max - 16GB Ram - 7500mAh battery");
        phone.setPrice(1000.00);
        phone.setImageUrl("https://i.ebayimg.com/images/g/B~0AAeSwr89o1hbf/s-l960.webp");
        phone.setCategory(electronics);

        Products Jersey = new Products();
        Jersey.setName("Jersey");
        Jersey.setDescription("High quality Liverpool jersey made with linen");
        Jersey.setPrice(200.00);
        Jersey.setImageUrl("https://i.ebayimg.com/images/g/tt0AAeSwHsVpXCMR/s-l1600.webp");
        Jersey.setCategory(clothing);

        Products Cement = new Products();
        Cement.setName("Bua cement");
        Cement.setDescription("Hig quality Bua cement");
        Cement.setPrice(500.00);
        Cement.setImageUrl("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRW20axZ26Edg1AUv4m16foaIpV8CZa2wex1g&s");
        Cement.setCategory(building);

        Products bPChecker = new Products();
        bPChecker.setName("Blood Pressure Monitor");
        bPChecker.setDescription("Check your BP anytime");
        bPChecker.setPrice(700.00);
        bPChecker.setImageUrl("https://ng.jumia.is/unsafe/fit-in/500x500/filters:fill(white)/product/78/6177193/1.jpg?8709");
        bPChecker.setCategory(health);
        productRepository.saveAll(Arrays.asList(phone, Jersey, Cement, bPChecker));
    }
}
