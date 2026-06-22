# Store Catalog - Quarkus REST API

A complete **Simple Store Catalog** REST API built with [Quarkus](https://quarkus.io/), Hibernate ORM with Panache, and PostgreSQL.

## 🛠️ Tech Stack

| Technology          | Version  | Role                        |
|---------------------|----------|-----------------------------|
| Java                | 17       | Runtime                     |
| Quarkus             | 3.8.4    | Framework                   |
| Hibernate ORM Panache | Latest | ORM / Data layer            |
| PostgreSQL          | 14+      | Database                    |
| REST (Jakarta RS)   | Latest   | REST API                    |
| Hibernate Validator | Latest   | Input validation            |

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/mangcoding/
│   │   ├── entity/
│   │   │   ├── Product.java          # Product JPA entity
│   │   │   └── Category.java         # Category JPA entity
│   │   ├── dto/
│   │   │   ├── ProductDTO.java        # Product request body
│   │   │   ├── CategoryDTO.java       # Category request body
│   │   │   └── ApiResponse.java       # Generic response wrapper
│   │   ├── service/
│   │   │   ├── ProductService.java    # Product business logic
│   │   │   └── CategoryService.java   # Category business logic
│   │   ├── resource/
│   │   │   ├── ProductResource.java   # /api/products endpoints
│   │   │   └── CategoryResource.java  # /api/categories endpoints
│   │   └── exception/
│   │       ├── ValidationExceptionMapper.java
│   │       ├── NotFoundExceptionMapper.java
│   │       ├── IllegalArgumentExceptionMapper.java
│   │       └── GlobalExceptionMapper.java
│   └── resources/
│       ├── application.properties     # Config
│       └── import.sql                 # Seed data (15 products)
└── test/
    └── java/com/mangcoding/
        └── ProductResourceTest.java   # Integration tests
```

---

## ⚙️ Prerequisites

1. **Java 17** – [Download](https://www.oracle.com/java/technologies/downloads/)
2. **PostgreSQL** – [Download](https://www.postgresql.org/download/)

---

## 🗄️ Database Setup

```bash
# Open psql
psql -U postgres

# Create the database
CREATE DATABASE store_catalog;

# Verify
\l

# Exit
\q
```

---

## ⚙️ Configuration

Edit `src/main/resources/application.properties`:

```properties
quarkus.datasource.username=postgres
quarkus.datasource.password=YOUR_PASSWORD_HERE
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/store_catalog
```

---

## 🚀 Running the Application

```bash
# Windows
mvnw.cmd quarkus:dev

# Linux / Mac
./mvnw quarkus:dev
```

Then open: **http://localhost:8080/q/dev**

---

## 📡 API Endpoints

### Products `/api/products`

| Method   | Path                          | Description                    |
|----------|-------------------------------|--------------------------------|
| `GET`    | `/api/products`               | Get all active products        |
| `GET`    | `/api/products?search=iphone` | Search products by keyword     |
| `GET`    | `/api/products?category=Electronics` | Filter by category    |
| `GET`    | `/api/products?minPrice=100&maxPrice=500` | Filter by price  |
| `GET`    | `/api/products?lowStock=true` | Get low-stock products         |
| `GET`    | `/api/products/stats`         | Get store statistics           |
| `GET`    | `/api/products/admin`         | Get all products (incl. inactive) |
| `GET`    | `/api/products/{id}`          | Get product by ID              |
| `POST`   | `/api/products`               | Create new product             |
| `PUT`    | `/api/products/{id}`          | Update product                 |
| `PATCH`  | `/api/products/{id}/stock?quantity=5` | Adjust stock          |
| `DELETE` | `/api/products/{id}`          | Soft-delete product            |
| `DELETE` | `/api/products/{id}/hard`     | Permanently delete product     |

### Categories `/api/categories`

| Method   | Path                      | Description             |
|----------|---------------------------|-------------------------|
| `GET`    | `/api/categories`         | Get all categories      |
| `GET`    | `/api/categories/{id}`    | Get category by ID      |
| `POST`   | `/api/categories`         | Create new category     |
| `PUT`    | `/api/categories/{id}`    | Update category         |
| `DELETE` | `/api/categories/{id}`    | Soft-delete category    |

---

## 📝 Example Requests

### Create a Product
```json
POST /api/products
{
    "name": "Wireless Mouse",
    "description": "Ergonomic wireless mouse with long battery life",
    "price": 250000,
    "stock": 50,
    "category": "Electronics",
    "imageUrl": "https://example.com/mouse.jpg"
}
```

### Response Format
```json
{
    "success": true,
    "message": "Product created successfully",
    "data": { ... },
    "timestamp": "2024-01-01T10:00:00"
}
```

---

## 🧪 Running Tests

```bash
mvnw.cmd test
```

---

## 🔗 Dev UI

Access the Quarkus Dev UI at: http://localhost:8080/q/dev
