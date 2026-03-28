package com.ecommerce.backend.controller;

import org.springframework.web.bind.annotation.*;

import com.ecommerce.backend.entity.CartItem;
import com.ecommerce.backend.service.CartService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService service;

    // ➕ Add to Cart
    @PostMapping("/add")
    public CartItem addToCart(@RequestParam Long productId,
                              @RequestParam Long userId,
                              @RequestParam(defaultValue = "1") int quantity) {
        return service.addToCart(productId, userId);
    }

    // 📥 Get User Cart
    @GetMapping("/user/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return service.getCart(userId);
    }

    // ➖ Remove Item
    @DeleteMapping("remove/{id}")
    public void remove(@PathVariable Long id) {
        service.removeItem(id);
    }

    @PatchMapping("update/{id}")
    public CartItem update(@PathVariable Long id,
                           @RequestParam int qty) {
        return service.updateQuantity(id, qty);
    }
}
