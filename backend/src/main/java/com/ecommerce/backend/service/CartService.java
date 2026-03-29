package com.ecommerce.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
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

    
    public CartItem addToCart(Long productId) {

    String userId = SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

    
    User user=userRepo.findById(Long.valueOf(userId)).get();
    Product product=productRepo.findById(productId).get();
    Optional<CartItem> existing =
        cartRepo.findByProductAndUser(product,user);

    if (existing.isPresent()) {
        CartItem item = existing.get();
        item.setQuantity(item.getQuantity() + 1);
        return cartRepo.save(item);
    } else {
        CartItem item = new CartItem();
        
        item.setUser(user);
        item.setProduct(product);
        item.setQuantity(1);
        return cartRepo.save(item);
    }
    }



    
    public List<CartItem> getCart() {
        String userId = SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();
        User user = userRepo.findById(Long.valueOf(userId)).get();
        
        return cartRepo.findByUser(user);
    }

    
    public void removeItem(Long cartItemId) {
        cartRepo.deleteById(cartItemId);
    }


    public CartItem updateQuantity(Long cartItemId, int qty) {
        CartItem item = cartRepo.findById(cartItemId).get();
        item.setQuantity(qty);
        return cartRepo.save(item);
    }
}
