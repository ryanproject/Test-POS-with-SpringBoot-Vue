package com.example.test_pos.service;

import com.example.test_pos.entity.Product;
import com.example.test_pos.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductByCode(String code) {
        return repo.findByProductCode(code)
                .orElseThrow(() -> new RuntimeException("Product not found: " + code));
    }

    public List<Product> getProductsByCategory(String category) {
        return repo.findByProductCategory(category);
    }

    public Product createProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(String code, Product updated) {
        Product existing = getProductByCode(code);
        existing.setProductName(updated.getProductName());
        existing.setProductPrice(updated.getProductPrice());
        existing.setProductCategory(updated.getProductCategory());
        existing.setProductCode(updated.getProductCode());
        return repo.save(existing);
    }

    public void deleteProduct(String code) {
        repo.deleteByProductCode(code);
    }
}
