package com.mangcoding.service;

import com.mangcoding.dto.CategoryDTO;
import com.mangcoding.entity.Category;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

/**
 * Service layer for Category business logic.
 */
@ApplicationScoped
public class CategoryService {

    /**
     * Get all active categories.
     */
    public List<Category> getAllCategories() {
        return Category.findAllActive();
    }

    /**
     * Get category by ID.
     */
    public Category getCategoryById(Long id) {
        Category category = Category.findById(id);
        if (category == null) {
            throw new NotFoundException("Category with ID " + id + " not found");
        }
        return category;
    }

    /**
     * Create a new category.
     */
    @Transactional
    public Category createCategory(CategoryDTO dto) {
        // Check for duplicate name
        Category existing = Category.findByName(dto.name);
        if (existing != null) {
            throw new IllegalArgumentException("Category with name '" + dto.name + "' already exists");
        }

        Category category = new Category();
        mapDtoToCategory(dto, category);
        category.persist();
        return category;
    }

    /**
     * Update an existing category.
     */
    @Transactional
    public Category updateCategory(Long id, CategoryDTO dto) {
        Category category = getCategoryById(id);

        // Check duplicate name if name changed
        if (!category.name.equalsIgnoreCase(dto.name)) {
            Category existing = Category.findByName(dto.name);
            if (existing != null) {
                throw new IllegalArgumentException("Category with name '" + dto.name + "' already exists");
            }
        }

        mapDtoToCategory(dto, category);
        return category;
    }

    /**
     * Soft-delete (deactivate) a category.
     */
    @Transactional
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        category.active = false;
    }

    // ── Private helpers ────────────────────────────────────────────────────

    private void mapDtoToCategory(CategoryDTO dto, Category category) {
        category.name = dto.name;
        category.description = dto.description;
        category.icon = dto.icon;
        if (dto.active != null) {
            category.active = dto.active;
        }
    }
}
