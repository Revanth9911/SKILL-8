package com.fsad.product.repository;

import com.fsad.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ProductRepository – Task 2 & 3
 *
 * Extends JpaRepository → gives standard CRUD methods for free.
 *
 * ─── DERIVED QUERY METHODS (Task 2) ─────────────────────────────────────────
 * Spring Data JPA parses the method name and auto-generates SQL at runtime.
 * No SQL / JPQL needed — the method name IS the query.
 *
 * ─── JPQL QUERIES with @Query (Task 3) ──────────────────────────────────────
 * JPQL uses entity class names and field names (not table/column names).
 * Example:  SELECT p FROM Product p  (NOT  SELECT * FROM product)
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // ══════════════════════════════════════════════════════════════════════════
    // TASK 2 – Derived Query Methods
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Task 2a – Find all products matching a given category.
     * Spring generates: SELECT * FROM product WHERE category = ?
     */
    List<Product> findByCategory(String category);

    /**
     * Task 2b – Find products whose price falls between min and max (inclusive).
     * Spring generates: SELECT * FROM product WHERE price BETWEEN ? AND ?
     */
    List<Product> findByPriceBetween(double min, double max);


    // ══════════════════════════════════════════════════════════════════════════
    // TASK 3 – JPQL Queries using @Query
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Task 3a – Sort all products by price in ascending order.
     * JPQL: operates on the Product entity, not the DB table.
     */
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> findAllSortedByPrice();

    /**
     * Task 3b – Fetch all products whose price is above a given value.
     * @Param binds the method parameter to the named JPQL parameter :price.
     */
    @Query("SELECT p FROM Product p WHERE p.price > :price ORDER BY p.price ASC")
    List<Product> findProductsAbovePrice(@Param("price") double price);

    /**
     * Task 3c – Fetch products by category using JPQL (case-insensitive).
     * LOWER() normalises both sides so "electronics" == "Electronics".
     */
    @Query("SELECT p FROM Product p WHERE LOWER(p.category) = LOWER(:category)")
    List<Product> findByCategoryJPQL(@Param("category") String category);
}
