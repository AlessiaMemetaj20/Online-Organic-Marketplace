package com.marketplace.organicmarketplace.controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import com.marketplace.organicmarketplace.repository.ProductRepository;
import com.marketplace.organicmarketplace.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductRepository productRepository;

    public CartController(CartService cartService, ProductRepository productRepository) {
        this.cartService = cartService;
        this.productRepository = productRepository;
    }

    @GetMapping
    public String cart(Model model) {
        var items = cartService.getItems();

        double total = 0;
        var productLines = new java.util.ArrayList<java.util.Map<String, Object>>();

        for (var entry : items.entrySet()) {
            var product = productRepository.findById(entry.getKey()).orElseThrow();
            int qty = entry.getValue();
            double lineTotal = product.getPrice() * qty;
            total += lineTotal;

            var row = new java.util.HashMap<String, Object>();
            row.put("product", product);
            row.put("qty", qty);
            row.put("lineTotal", lineTotal);
            productLines.add(row);
        }

        model.addAttribute("lines", productLines);
        model.addAttribute("total", total);
        return "cart";
    }

    @GetMapping("/add/{id}")
    public String add(@PathVariable Long id) {
        cartService.add(id);
        return "redirect:/cart";
    }
    @PostMapping("/clear")
    public String clear() {
        cartService.clear();
        return "redirect:/cart";
    }
    @PostMapping("/update")
    public String update(@RequestParam Long productId, @RequestParam int qty) {
        cartService.setQty(productId, qty);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String remove(@RequestParam Long productId) {
        cartService.remove(productId);
        return "redirect:/cart";
    }
}