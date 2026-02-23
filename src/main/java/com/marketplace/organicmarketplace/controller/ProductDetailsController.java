package com.marketplace.organicmarketplace.controller;

import com.marketplace.organicmarketplace.entity.Review;
import com.marketplace.organicmarketplace.repository.ProductRepository;
import com.marketplace.organicmarketplace.repository.ReviewRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class ProductDetailsController {

    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;

    public ProductDetailsController(ProductRepository productRepository, ReviewRepository reviewRepository) {
        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/products/{id}")
    public String details(@PathVariable Long id, Model model) {
        var product = productRepository.findById(id).orElseThrow();

        model.addAttribute("product", product);
        model.addAttribute("reviews", reviewRepository.findByProductIdOrderByCreatedAtDesc(id));

        // form bosh
        Review newReview = new Review();
        newReview.setRating(5);
        model.addAttribute("newReview", newReview);

        return "product-details";
    }

    @PostMapping("/products/{id}/reviews")
    public String addReview(@PathVariable Long id,
                            @RequestParam int rating,
                            @RequestParam String comment,
                            Authentication auth) {

        var product = productRepository.findById(id).orElseThrow();
        String username = (auth == null) ? "guest" : auth.getName();

        Review review = new Review();          // <-- i ri, pa ID
        review.setProduct(product);
        review.setUsername(username);
        review.setCreatedAt(java.time.LocalDateTime.now());

        // sigurim rating 1-5
        if (rating < 1) rating = 1;
        if (rating > 5) rating = 5;

        review.setRating(rating);
        review.setComment(comment);

        reviewRepository.save(review);

        return "redirect:/products/" + id;
    }
}