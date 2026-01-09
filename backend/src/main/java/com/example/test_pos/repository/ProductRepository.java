package com.example.test_pos.repository;

import com.example.test_pos.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    Optional<Product> findByProductCode(String productCode);

    List<Product> findByProductCategory(String productCategory);

    void deleteByProductCode(String productCode);
}
