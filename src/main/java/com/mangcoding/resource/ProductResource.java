package com.mangcoding.resource;

import com.mangcoding.dto.ApiResponse;
import com.mangcoding.dto.ProductDTO;
import com.mangcoding.entity.Product;
import com.mangcoding.service.ProductService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * REST endpoint for Product CRUD and queries.
 * Base path: /api/products
 */
@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    ProductService productService;

    // ── GET /api/products ──────────────────────────────────────────────────
    /**
     * Get all active products.
     * Optional query params: category, search, minPrice, maxPrice, lowStock
     */
    @GET
    public Response getAllProducts(
            @QueryParam("category") String category,
            @QueryParam("search")   String search,
            @QueryParam("minPrice") BigDecimal minPrice,
            @QueryParam("maxPrice") BigDecimal maxPrice,
            @QueryParam("lowStock") @DefaultValue("false") boolean lowStock) {

        List<Product> products;

        if (search != null && !search.isBlank()) {
            products = productService.searchProducts(search);
        } else if (category != null && !category.isBlank()) {
            products = productService.getProductsByCategory(category);
        } else if (minPrice != null && maxPrice != null) {
            products = productService.getProductsByPriceRange(minPrice, maxPrice);
        } else if (lowStock) {
            products = productService.getLowStockProducts(5);
        } else {
            products = productService.getAllProducts();
        }

        return Response.ok(ApiResponse.success(products,
                "Retrieved " + products.size() + " product(s)")).build();
    }

    // ── GET /api/products/admin ────────────────────────────────────────────
    /**
     * Get all products including inactive ones (admin only).
     */
    @GET
    @Path("/admin")
    public Response getAllProductsAdmin() {
        List<Product> products = productService.getAllProductsAdmin();
        return Response.ok(ApiResponse.success(products,
                "Retrieved " + products.size() + " product(s) (admin view)")).build();
    }

    // ── GET /api/products/stats ────────────────────────────────────────────
    /**
     * Get store statistics.
     */
    @GET
    @Path("/stats")
    public Response getStats() {
        ProductService.StoreStats stats = productService.getStats();
        return Response.ok(ApiResponse.success(stats, "Store statistics")).build();
    }

    // ── GET /api/products/{id} ─────────────────────────────────────────────
    /**
     * Get a single product by ID.
     */
    @GET
    @Path("/{id}")
    public Response getProductById(@PathParam("id") Long id) {
        Product product = productService.getProductById(id);
        return Response.ok(ApiResponse.success(product, "Product found")).build();
    }

    // ── POST /api/products ─────────────────────────────────────────────────
    /**
     * Create a new product.
     */
    @POST
    public Response createProduct(@Valid ProductDTO dto) {
        Product product = productService.createProduct(dto);
        return Response
                .status(Response.Status.CREATED)
                .entity(ApiResponse.success(product, "Product created successfully"))
                .build();
    }

    // ── PUT /api/products/{id} ─────────────────────────────────────────────
    /**
     * Update an existing product.
     */
    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") Long id, @Valid ProductDTO dto) {
        Product product = productService.updateProduct(id, dto);
        return Response.ok(ApiResponse.success(product, "Product updated successfully")).build();
    }

    // ── PATCH /api/products/{id}/stock ─────────────────────────────────────
    /**
     * Adjust stock quantity (positive = restock, negative = reduce).
     */
    @PATCH
    @Path("/{id}/stock")
    public Response updateStock(@PathParam("id") Long id,
                                @QueryParam("quantity") @DefaultValue("0") int quantity) {
        Product product = productService.updateStock(id, quantity);
        return Response.ok(ApiResponse.success(product,
                "Stock updated. New stock: " + product.stock)).build();
    }

    // ── DELETE /api/products/{id} ──────────────────────────────────────────
    /**
     * Soft-delete (deactivate) a product.
     */
    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") Long id) {
        productService.deleteProduct(id);
        return Response.ok(ApiResponse.success(
                Map.of("id", id), "Product deactivated successfully")).build();
    }

    // ── DELETE /api/products/{id}/hard ────────────────────────────────────
    /**
     * Permanently delete a product from the database.
     */
    @DELETE
    @Path("/{id}/hard")
    public Response hardDeleteProduct(@PathParam("id") Long id) {
        productService.hardDeleteProduct(id);
        return Response.ok(ApiResponse.success(
                Map.of("id", id), "Product permanently deleted")).build();
    }
}
