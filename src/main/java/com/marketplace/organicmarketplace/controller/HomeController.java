package com.marketplace.organicmarketplace.controller;

import com.marketplace.organicmarketplace.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        var featured = productRepository.findByAuthorizedTrue()
                .stream()
                .limit(6)
                .toList();

        model.addAttribute("featured", featured);
        return "home";
    }
}