package com.marketplace.organicmarketplace.controller;

import com.marketplace.organicmarketplace.repository.ProductRepository;
import com.marketplace.organicmarketplace.repository.ReviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;

@Controller
public class ProductController {

    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;

    public ProductController(ProductRepository productRepository, ReviewRepository reviewRepository) {
        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/products")
    public String products(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String category,
            Model model
    ) {
        boolean hasQ = (q != null && !q.isBlank());
        boolean hasCat = (category != null && !category.isBlank() && !category.equalsIgnoreCase("all"));

        List<com.marketplace.organicmarketplace.entity.Product> list;

        if (hasQ && hasCat) {
            list = productRepository.findByAuthorizedTrueAndCategoryAndNameContainingIgnoreCase(category, q);
        } else if (hasQ) {
            list = productRepository.findByAuthorizedTrueAndNameContainingIgnoreCase(q);
        } else if (hasCat) {
            list = productRepository.findByAuthorizedTrueAndCategory(category);
        } else {
            list = productRepository.findByAuthorizedTrue();
        }

        model.addAttribute("products", list);

        // categories për dropdown (nga DB)
        Set<String> categories = new LinkedHashSet<>();
        productRepository.findAll().forEach(p -> {
            if (p.getCategory() != null && !p.getCategory().isBlank()) categories.add(p.getCategory());
        });

        model.addAttribute("categories", categories);
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("category", category == null ? "all" : category);

        // review count + avg rating per product
        Map<Long, Long> reviewCounts = new HashMap<>();
        Map<Long, Double> avgRatings = new HashMap<>();

        for (var p : list) {
            reviewCounts.put(p.getId(), reviewRepository.countByProductId(p.getId()));
            Double avg = reviewRepository.avgRatingByProductId(p.getId());
            avgRatings.put(p.getId(), avg == null ? 0.0 : avg);
        }

        model.addAttribute("reviewCounts", reviewCounts);
        model.addAttribute("avgRatings", avgRatings);

        return "products";
    }
}