package com.mangcoding.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * Data Transfer Object for creating or updating a Product.
 * Used to decouple HTTP request body from the entity.
 */
public class ProductDTO {

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 255, message = "Product name must be between 2 and 255 characters")
    public String name;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    public String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Invalid price format (max 10 digits, 2 decimal)")
    public BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock cannot be negative")
    public Integer stock;

    @Size(max = 100, message = "Category cannot exceed 100 characters")
    public String category;

    @Size(max = 500, message = "Image URL cannot exceed 500 characters")
    public String imageUrl;

    public Boolean active;
}
