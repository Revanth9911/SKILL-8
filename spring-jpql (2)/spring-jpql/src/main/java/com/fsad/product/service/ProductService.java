package com.fsad.product.service;

import com.fsad.product.entity.Product;
import com.fsad.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ProductService
 * Business logic layer — delegates all queries to ProductRepository.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ── All products ──────────────────────────────────────────────────────────
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ── Task 2a – Derived: find by category ───────────────────────────────────
    public List<Product> getByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // ── Task 2b – Derived: price range ────────────────────────────────────────
    public List<Product> getByPriceRange(double min, double max) {
        return productRepository.findByPriceBetween(min, max);
    }

    // ── Task 3a – JPQL: sorted by price ──────────────────────────────────────
    public List<Product> getAllSortedByPrice() {
        return productRepository.findAllSortedByPrice();
    }

    // ── Task 3b – JPQL: above a price ────────────────────────────────────────
    public List<Product> getExpensiveProducts(double price) {
        return productRepository.findProductsAbovePrice(price);
    }

    // ── Task 3c – JPQL: category (case-insensitive) ───────────────────────────
    public List<Product> getByCategoryJPQL(String category) {
        return productRepository.findByCategoryJPQL(category);
    }
}
