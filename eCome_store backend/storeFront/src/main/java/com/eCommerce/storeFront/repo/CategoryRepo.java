package com.eCommerce.storeFront.repo;

import com.eCommerce.storeFront.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {
//    Category findByCategoryId(Long categoryId);
}
