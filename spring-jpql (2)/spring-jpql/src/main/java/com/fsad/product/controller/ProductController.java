package com.fsad.product.controller;

import com.fsad.product.entity.Product;
import com.fsad.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProductController – Task 4
 *
 * REST endpoints to test all query methods via Postman or browser.
 *
 * ┌──────────────────────────────────────────────────────────────────────────┐
 * │  ENDPOINT                              │  Query Type                     │
 * ├──────────────────────────────────────────────────────────────────────────┤
 * │  GET /products                         │  findAll() – all products        │
 * │  GET /products/category/{category}     │  Task 4a – derived query         │
 * │  GET /products/filter?min=&max=        │  Task 4b – derived (price range) │
 * │  GET /products/sorted                  │  Task 4c – JPQL sort by price    │
 * │  GET /products/expensive/{price}       │  Task 4d – JPQL above price      │
 * │  GET /products/search/{category}       │  JPQL – case-insensitive search  │
 * │  POST /products                        │  Add new product                 │
 * └──────────────────────────────────────────────────────────────────────────┘
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ── GET all products ──────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // ── Task 4a – /products/category/{category} ───────────────────────────────
    /**
     * Derived query: findByCategory(String category)
     * Example: GET /products/category/Electronics
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        List<Product> products = productService.getByCategory(category);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // ── Task 4b – /products/filter?min=&max= ─────────────────────────────────
    /**
     * Derived query: findByPriceBetween(double min, double max)
     * Example: GET /products/filter?min=1000&max=15000
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByPrice(
            @RequestParam double min,
            @RequestParam double max) {
        List<Product> products = productService.getByPriceRange(min, max);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // ── Task 4c – /products/sorted ────────────────────────────────────────────
    /**
     * JPQL: SELECT p FROM Product p ORDER BY p.price ASC
     * Example: GET /products/sorted
     */
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedByPrice() {
        return ResponseEntity.ok(productService.getAllSortedByPrice());
    }

    // ── Task 4d – /products/expensive/{price} ────────────────────────────────
    /**
     * JPQL: SELECT p FROM Product p WHERE p.price > :price ORDER BY p.price ASC
     * Example: GET /products/expensive/10000
     */
    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> getExpensive(@PathVariable double price) {
        List<Product> products = productService.getExpensiveProducts(price);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // ── JPQL category search (case-insensitive) ───────────────────────────────
    /**
     * JPQL: LOWER(p.category) = LOWER(:category)
     * Example: GET /products/search/electronics  (works regardless of case)
     */
    @GetMapping("/search/{category}")
    public ResponseEntity<List<Product>> searchByCategory(@PathVariable String category) {
        List<Product> products = productService.getByCategoryJPQL(category);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    @Autowired
    private com.fsad.product.repository.ProductRepository productRepository;

    // ── POST – add a new product ──────────────────────────────────────────────
    // Body: { "name": "OnePlus 12", "category": "Electronics", "price": 64999 }
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product saved = productRepository.save(product);
        return ResponseEntity.ok(saved);
    }
}
