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

    
    @PostMapping("/add/product/{productId}")
    public CartItem addToCart(@PathVariable Long productId) {
        return service.addToCart(productId);
    }

    
    @GetMapping("/user")
    public List<CartItem> getCart() {
        return service.getCart();
    }

   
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
