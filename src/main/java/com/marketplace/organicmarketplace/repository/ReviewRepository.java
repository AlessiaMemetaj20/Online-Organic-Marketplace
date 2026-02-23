package com.marketplace.organicmarketplace.repository;

import com.marketplace.organicmarketplace.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductIdOrderByCreatedAtDesc(Long productId);
    long countByProductId(Long productId);

    @org.springframework.data.jpa.repository.Query("select avg(r.rating) from Review r where r.product.id = :productId")
    Double avgRatingByProductId(@org.springframework.data.repository.query.Param("productId") Long productId);
}