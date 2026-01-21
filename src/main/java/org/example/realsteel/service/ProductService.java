package org.example.realsteel.service;

import lombok.RequiredArgsConstructor;
import org.example.realsteel.entity.Product;
import org.example.realsteel.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product getById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public void delete(Long productId) {
        productRepository.deleteById(productId);
    }
}
