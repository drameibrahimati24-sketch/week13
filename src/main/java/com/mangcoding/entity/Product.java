package com.mangcoding.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Product entity representing items in the store catalog.
 * Extends PanacheEntity which provides an auto-generated Long ID field.
 */
@Entity
@Table(name = "products")
public class Product extends PanacheEntity {

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 255, message = "Product name must be between 2 and 255 characters")
    @Column(nullable = false)
    public String name;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    @Column(length = 1000)
    public String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Invalid price format")
    @Column(nullable = false, precision = 12, scale = 2)
    public BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    public Integer stock;

    @Size(max = 100, message = "Category cannot exceed 100 characters")
    @Column(length = 100)
    public String category;

    @Size(max = 500, message = "Image URL cannot exceed 500 characters")
    @Column(name = "image_url", length = 500)
    public String imageUrl;

    @Column(nullable = false)
    public Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ── Panache query methods ──────────────────────────────────────────────

    /**
     * Find all active products.
     */
    public static List<Product> findAllActive() {
        return list("active", true);
    }

    /**
     * Find products by category (case-insensitive).
     */
    public static List<Product> findByCategory(String category) {
        return list("LOWER(category) = LOWER(?1) AND active = true", category);
    }

    /**
     * Search products by name or description keyword.
     */
    public static List<Product> search(String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";
        return list("LOWER(name) LIKE ?1 OR LOWER(description) LIKE ?2 AND active = true",
                pattern, pattern);
    }

    /**
     * Find products with low stock (stock <= threshold).
     */
    public static List<Product> findLowStock(int threshold) {
        return list("stock <= ?1 AND active = true", threshold);
    }

    /**
     * Find products in a price range.
     */
    public static List<Product> findByPriceRange(BigDecimal min, BigDecimal max) {
        return list("price >= ?1 AND price <= ?2 AND active = true", min, max);
    }

    /**
     * Count active products.
     */
    public static long countActive() {
        return count("active", true);
    }
}
