package com.marketplace.organicmarketplace.service;

import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class CartService {

    // productId -> qty
    private final Map<Long, Integer> items = new LinkedHashMap<>();

    public void add(Long productId) {
        items.put(productId, items.getOrDefault(productId, 0) + 1);
    }

    public void remove(Long productId) {
        items.remove(productId);
    }

    public void setQty(Long productId, int qty) {
        if (qty <= 0) items.remove(productId);
        else items.put(productId, qty);
    }

    public Map<Long, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}