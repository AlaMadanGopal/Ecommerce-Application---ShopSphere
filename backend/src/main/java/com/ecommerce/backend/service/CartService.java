package com.ecommerce.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.backend.entity.CartItem;
import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.CartRepository;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    // ➕ Add to Cart
    public CartItem addToCart(Long productId, Long userId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<CartItem> existing =
                cartRepo.findByProductAndUser(product, user);

        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + 1);
            return cartRepo.save(item);
        } else {
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setUser(user);
            item.setQuantity(1);
            return cartRepo.save(item);
        }
    }

    // 📥 Get Cart by User
    public List<CartItem> getCart(Long userId) {
        User user = userRepo.findById(userId).get();
        return cartRepo.findByUser(user);
    }

    // ➖ Remove Item
    public void removeItem(Long cartItemId) {
        cartRepo.deleteById(cartItemId);
    }

    // 🔄 Update Quantity
    public CartItem updateQuantity(Long cartItemId, int qty) {
        CartItem item = cartRepo.findById(cartItemId).get();
        item.setQuantity(qty);
        return cartRepo.save(item);
    }
}
