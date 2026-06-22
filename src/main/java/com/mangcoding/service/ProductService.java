package com.mangcoding.service;

import com.mangcoding.dto.ProductDTO;
import com.mangcoding.entity.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service layer for Product business logic.
 */
@ApplicationScoped
public class ProductService {

    /**
     * Get all active products.
     */
    public List<Product> getAllProducts() {
        return Product.findAllActive();
    }

    /**
     * Get all products including inactive (admin use).
     */
    public List<Product> getAllProductsAdmin() {
        return Product.listAll();
    }

    /**
     * Get a product by ID.
     */
    public Product getProductById(Long id) {
        Product product = Product.findById(id);
        if (product == null) {
            throw new NotFoundException("Product with ID " + id + " not found");
        }
        return product;
    }

    /**
     * Get products by category.
     */
    public List<Product> getProductsByCategory(String category) {
        return Product.findByCategory(category);
    }

    /**
     * Search products by keyword.
     */
    public List<Product> searchProducts(String keyword) {
        return Product.search(keyword);
    }

    /**
     * Get products with low stock.
     */
    public List<Product> getLowStockProducts(int threshold) {
        return Product.findLowStock(threshold);
    }

    /**
     * Get products within a price range.
     */
    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return Product.findByPriceRange(min, max);
    }

    /**
     * Create a new product.
     */
    @Transactional
    public Product createProduct(ProductDTO dto) {
        Product product = new Product();
        mapDtoToProduct(dto, product);
        product.persist();
        return product;
    }

    /**
     * Update an existing product.
     */
    @Transactional
    public Product updateProduct(Long id, ProductDTO dto) {
        Product product = getProductById(id);
        mapDtoToProduct(dto, product);
        return product;
    }

    /**
     * Soft-delete (deactivate) a product.
     */
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.active = false;
    }

    /**
     * Hard-delete a product permanently.
     */
    @Transactional
    public void hardDeleteProduct(Long id) {
        Product product = getProductById(id);
        product.delete();
    }

    /**
     * Update stock quantity.
     */
    @Transactional
    public Product updateStock(Long id, int quantity) {
        Product product = getProductById(id);
        int newStock = product.stock + quantity;
        if (newStock < 0) {
            throw new IllegalArgumentException("Insufficient stock. Current stock: " + product.stock);
        }
        product.stock = newStock;
        return product;
    }

    /**
     * Get store statistics.
     */
    public StoreStats getStats() {
        long totalProducts = Product.countActive();
        long totalCategories = Product.count("SELECT COUNT(DISTINCT p.category) FROM Product p WHERE p.active = true");
        long lowStockCount = Product.count("stock <= 5 AND active = true");
        long outOfStockCount = Product.count("stock = 0 AND active = true");
        return new StoreStats(totalProducts, totalCategories, lowStockCount, outOfStockCount);
    }

    // ── Private helpers ────────────────────────────────────────────────────

    private void mapDtoToProduct(ProductDTO dto, Product product) {
        product.name = dto.name;
        product.description = dto.description;
        product.price = dto.price;
        product.stock = dto.stock;
        product.category = dto.category;
        product.imageUrl = dto.imageUrl;
        if (dto.active != null) {
            product.active = dto.active;
        }
    }

    // ── Inner record for stats ─────────────────────────────────────────────

    public record StoreStats(
        long totalProducts,
        long totalCategories,
        long lowStockCount,
        long outOfStockCount
    ) {}
}
