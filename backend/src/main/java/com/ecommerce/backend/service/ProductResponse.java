package com.ecommerce.backend.service;

import java.util.List;

import com.ecommerce.backend.DTO.ProductDTO;

public class ProductResponse {

    private List<ProductDTO> products;

    // Getter
    public List<ProductDTO> getProducts() {
        return products;
    }

    // Setter
    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }
}