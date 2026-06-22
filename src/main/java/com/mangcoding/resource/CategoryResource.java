package com.mangcoding.resource;

import com.mangcoding.dto.ApiResponse;
import com.mangcoding.dto.CategoryDTO;
import com.mangcoding.entity.Category;
import com.mangcoding.service.CategoryService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;

/**
 * REST endpoint for Category CRUD.
 * Base path: /api/categories
 */
@Path("/api/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {

    @Inject
    CategoryService categoryService;

    // ── GET /api/categories ────────────────────────────────────────────────
    /**
     * Get all active categories.
     */
    @GET
    public Response getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return Response.ok(ApiResponse.success(categories,
                "Retrieved " + categories.size() + " category(ies)")).build();
    }

    // ── GET /api/categories/{id} ───────────────────────────────────────────
    /**
     * Get a category by ID.
     */
    @GET
    @Path("/{id}")
    public Response getCategoryById(@PathParam("id") Long id) {
        Category category = categoryService.getCategoryById(id);
        return Response.ok(ApiResponse.success(category, "Category found")).build();
    }

    // ── POST /api/categories ───────────────────────────────────────────────
    /**
     * Create a new category.
     */
    @POST
    public Response createCategory(@Valid CategoryDTO dto) {
        Category category = categoryService.createCategory(dto);
        return Response
                .status(Response.Status.CREATED)
                .entity(ApiResponse.success(category, "Category created successfully"))
                .build();
    }

    // ── PUT /api/categories/{id} ───────────────────────────────────────────
    /**
     * Update an existing category.
     */
    @PUT
    @Path("/{id}")
    public Response updateCategory(@PathParam("id") Long id, @Valid CategoryDTO dto) {
        Category category = categoryService.updateCategory(id, dto);
        return Response.ok(ApiResponse.success(category, "Category updated successfully")).build();
    }

    // ── DELETE /api/categories/{id} ────────────────────────────────────────
    /**
     * Soft-delete (deactivate) a category.
     */
    @DELETE
    @Path("/{id}")
    public Response deleteCategory(@PathParam("id") Long id) {
        categoryService.deleteCategory(id);
        return Response.ok(ApiResponse.success(
                Map.of("id", id), "Category deactivated successfully")).build();
    }
}
