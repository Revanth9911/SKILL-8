package com.fsad.product.entity;

import jakarta.persistence.*;

/**
 * Product Entity – Task 1
 *
 * Maps to the PRODUCT table in the H2 in-memory database.
 * Fields: id, name, category, price
 */
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private double price;

    // ─── Constructors ─────────────────────────────────────────────────────────
    public Product() {}

    public Product(String name, String category, double price) {
        this.name     = name;
        this.category = category;
        this.price    = price;
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────
    public Long   getId()               { return id;       }
    public void   setId(Long id)        { this.id = id;    }

    public String getName()             { return name;     }
    public void   setName(String name)  { this.name = name;}

    public String getCategory()                  { return category;          }
    public void   setCategory(String category)   { this.category = category; }

    public double getPrice()             { return price;      }
    public void   setPrice(double price) { this.price = price;}

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', category='" +
               category + "', price=" + price + "}";
    }
}
