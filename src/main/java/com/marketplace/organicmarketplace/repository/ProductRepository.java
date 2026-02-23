package com.marketplace.organicmarketplace.repository;

import com.marketplace.organicmarketplace.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByAuthorizedTrue();

    List<Product> findByAuthorizedTrueAndNameContainingIgnoreCase(String name);

    List<Product> findByAuthorizedTrueAndCategory(String category);

    List<Product> findByAuthorizedTrueAndCategoryAndNameContainingIgnoreCase(String category, String name);
}