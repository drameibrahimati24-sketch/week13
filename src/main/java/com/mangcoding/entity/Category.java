package com.mangcoding.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Category entity for organizing products.
 */
@Entity
@Table(name = "categories")
public class Category extends PanacheEntity {

    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 100, message = "Category name must be between 2 and 100 characters")
    @Column(nullable = false, unique = true)
    public String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Column(length = 500)
    public String description;

    @Size(max = 50, message = "Icon cannot exceed 50 characters")
    @Column(length = 50)
    public String icon;

    @Column(nullable = false)
    public Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    // ── Panache query methods ──────────────────────────────────────────────

    public static List<Category> findAllActive() {
        return list("active", true);
    }

    public static Category findByName(String name) {
        return find("LOWER(name) = LOWER(?1)", name).firstResult();
    }
}
