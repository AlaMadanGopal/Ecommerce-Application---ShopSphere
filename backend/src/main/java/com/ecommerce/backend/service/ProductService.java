package com.ecommerce.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ecommerce.backend.DTO.ProductDTO;
import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public void loadProducts() {

        // ✅ ADD THIS CHECK HERE
        if (repo.count() > 0) {
            return; // already loaded
        }

        RestTemplate restTemplate = new RestTemplate();
        String url = "https://dummyjson.com/products";

        ProductResponse response =
                restTemplate.getForObject(url, ProductResponse.class);

        for (ProductDTO dto : response.getProducts()) {
            Product product=new Product();
            product.setName(dto.getTitle());
            product.setPrice(dto.getPrice());
            product.setThumbnail(dto.getThumbnail());

            repo.save(product);
        }
    }
    public List<Product> getAllProducts() {
    return repo.findAll();
}
}