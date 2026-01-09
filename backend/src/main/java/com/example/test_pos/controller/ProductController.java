package com.example.test_pos.controller;

import com.example.test_pos.entity.Product;
import com.example.test_pos.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/code/{code}")
    public Product getProductByCode(@PathVariable String code) {
        return service.getProductByCode(code);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return service.getProductsByCategory(category);
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return service.createProduct(product);
    }

    @PutMapping("/code/{code}")
    public Product updateProduct(@PathVariable String code, @RequestBody Product product) {
        return service.updateProduct(code, product);
    }

    @DeleteMapping("/code/{code}")
    public void deleteProduct(@PathVariable String code) {
        service.deleteProduct(code);
    }
}
