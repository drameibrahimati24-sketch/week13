package com.mangcoding.dto;

import jakarta.validation.constraints.*;

/**
 * Data Transfer Object for creating or updating a Category.
 */
public class CategoryDTO {

    @NotBlank(message = "Category name is required")
    @Size(min = 2, max = 100, message = "Category name must be between 2 and 100 characters")
    public String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    public String description;

    @Size(max = 50, message = "Icon cannot exceed 50 characters")
    public String icon;

    public Boolean active;
}
