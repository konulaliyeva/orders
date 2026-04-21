package com.example.oders.service;

import com.example.oders.model.Product;
import com.example.oders.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        productRepository.deleteById(productId);
    }
}
