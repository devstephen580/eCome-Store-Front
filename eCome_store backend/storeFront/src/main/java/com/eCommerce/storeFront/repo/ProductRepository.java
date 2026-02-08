package com.eCommerce.storeFront.repo;

import com.eCommerce.storeFront.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@org.springframework.stereotype.Repository
public interface ProductRepository extends JpaRepository<Products, Long> {
   List<Products> findByCategoryId(Long id);
}
