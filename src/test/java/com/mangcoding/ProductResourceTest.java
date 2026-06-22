package com.mangcoding;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

/**
 * Integration tests for ProductResource endpoints.
 */
@QuarkusTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductResourceTest {

    private static Long createdProductId;

    @Test
    @Order(1)
    public void testGetAllProducts() {
        given()
            .when().get("/api/products")
            .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("success", is(true))
                .body("data", notNullValue());
    }

    @Test
    @Order(2)
    public void testCreateProduct() {
        String requestBody = """
            {
                "name": "Test Product",
                "description": "A test product for unit testing",
                "price": 99000,
                "stock": 10,
                "category": "Electronics"
            }
            """;

        createdProductId = given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when().post("/api/products")
            .then()
                .statusCode(201)
                .body("success", is(true))
                .body("data.name", is("Test Product"))
                .body("data.price", is(99000.0f))
                .body("data.stock", is(10))
                .extract().jsonPath().getLong("data.id");
    }

    @Test
    @Order(3)
    public void testGetProductById() {
        if (createdProductId == null) return;

        given()
            .when().get("/api/products/" + createdProductId)
            .then()
                .statusCode(200)
                .body("success", is(true))
                .body("data.id", is(createdProductId.intValue()));
    }

    @Test
    @Order(4)
    public void testUpdateProduct() {
        if (createdProductId == null) return;

        String requestBody = """
            {
                "name": "Updated Test Product",
                "description": "Updated description",
                "price": 149000,
                "stock": 20,
                "category": "Electronics"
            }
            """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when().put("/api/products/" + createdProductId)
            .then()
                .statusCode(200)
                .body("success", is(true))
                .body("data.name", is("Updated Test Product"))
                .body("data.price", is(149000.0f));
    }

    @Test
    @Order(5)
    public void testUpdateStock() {
        if (createdProductId == null) return;

        given()
            .when().patch("/api/products/" + createdProductId + "/stock?quantity=5")
            .then()
                .statusCode(200)
                .body("success", is(true));
    }

    @Test
    @Order(6)
    public void testSearchProducts() {
        given()
            .queryParam("search", "iPhone")
            .when().get("/api/products")
            .then()
                .statusCode(200)
                .body("success", is(true));
    }

    @Test
    @Order(7)
    public void testFilterByCategory() {
        given()
            .queryParam("category", "Electronics")
            .when().get("/api/products")
            .then()
                .statusCode(200)
                .body("success", is(true));
    }

    @Test
    @Order(8)
    public void testGetStats() {
        given()
            .when().get("/api/products/stats")
            .then()
                .statusCode(200)
                .body("success", is(true))
                .body("data.totalProducts", notNullValue());
    }

    @Test
    @Order(9)
    public void testCreateProductValidationFail() {
        String requestBody = """
            {
                "name": "",
                "price": -100
            }
            """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when().post("/api/products")
            .then()
                .statusCode(400)
                .body("success", is(false));
    }

    @Test
    @Order(10)
    public void testGetProductNotFound() {
        given()
            .when().get("/api/products/999999")
            .then()
                .statusCode(404)
                .body("success", is(false));
    }

    @Test
    @Order(11)
    public void testDeleteProduct() {
        if (createdProductId == null) return;

        given()
            .when().delete("/api/products/" + createdProductId)
            .then()
                .statusCode(200)
                .body("success", is(true));
    }
}
