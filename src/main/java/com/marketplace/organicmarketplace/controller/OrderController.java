package com.marketplace.organicmarketplace.controller;

import com.marketplace.organicmarketplace.entity.Order;
import com.marketplace.organicmarketplace.entity.OrderItem;
import com.marketplace.organicmarketplace.repository.OrderRepository;
import com.marketplace.organicmarketplace.repository.ProductRepository;
import com.marketplace.organicmarketplace.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;

    public OrderController(OrderRepository orderRepository,
                           ProductRepository productRepository,
                           CartService cartService) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.cartService = cartService;
    }

    @GetMapping
    public String myOrders(Model model, Authentication auth) {
        String username = (auth == null) ? "guest" : auth.getName();
        model.addAttribute("orders", orderRepository.findByUsernameOrderByCreatedAtDesc(username));
        return "orders";
    }

    @PostMapping("/checkout")
    public String checkout(Authentication auth) {
        String username = (auth == null) ? "guest" : auth.getName();

        var items = cartService.getItems();
        if (items.isEmpty()) {
            return "redirect:/cart";
        }

        Order order = new Order();
        order.setUsername(username);
        order.setStatus("pending");
        order.setCreatedAt(LocalDateTime.now());

        items.forEach((productId, qty) -> {
            var product = productRepository.findById(productId).orElseThrow();

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(qty);
            item.setUnitPrice(product.getPrice());

            order.addItem(item);
        });

        orderRepository.save(order);
        cartService.clear();

        return "redirect:/orders";
    }
}