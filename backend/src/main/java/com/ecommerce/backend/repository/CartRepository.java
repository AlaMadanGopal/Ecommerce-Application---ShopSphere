package com.ecommerce.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.backend.entity.CartItem;
import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.entity.User;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByProductAndUser(Product product, User user);

    List<CartItem> findByUser(User user);
}
