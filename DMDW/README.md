# DMDW Spring Implementation

This project implements the OLTP design using Spring Boot, Spring Data JPA, and Microsoft SQL Server.

## ER Diagram

```mermaid
erDiagram
    CUSTOMER ||--o{ SALES : places
    PRODUCT  ||--o{ SALES : contains
    LOCATION ||--o{ SALES : occurs_at

    CUSTOMER {
        BIGINT id PK
        VARCHAR first_name
        VARCHAR last_name
        VARCHAR email UK
        VARCHAR phone
        TIMESTAMP created_at
    }

    PRODUCT {
        BIGINT id PK
        VARCHAR product_name
        VARCHAR sku UK
        VARCHAR category
        DECIMAL unit_price
        BOOLEAN active
        TIMESTAMP created_at
    }

    LOCATION {
        BIGINT id PK
        VARCHAR location_name
        VARCHAR city
        VARCHAR state_province
        VARCHAR country
        VARCHAR postal_code
        TIMESTAMP created_at
    }

    SALES {
        BIGINT id PK
        TIMESTAMP sale_datetime
        BIGINT customer_id FK
        BIGINT product_id FK
        BIGINT location_id FK
        INT quantity
        DECIMAL unit_price_at_sale
        DECIMAL discount_amount
        DECIMAL tax_amount
    }
```

## Run

```bash
mvn spring-boot:run
```

- App: `http://localhost:8080`

## SQL Server Setup (SSMS)

Run this once in SSMS:

```sql
IF DB_ID('dmdwdb') IS NULL
BEGIN
        CREATE DATABASE dmdwdb;
END;
GO
```

Then ensure `src/main/resources/application.properties` matches your SQL Server login details.

## Required Query APIs

1. Sales for a given product by location over a period of time:

```http
GET /api/reports/product/{productId}/sales-by-location?start=2026-03-01T00:00:00&end=2026-03-31T23:59:59
```

2. Maximum number of sales (max daily units) for a product for a given location over a period:

```http
GET /api/reports/product/{productId}/location/{locationId}/max-daily-sales?start=2026-03-01T00:00:00&end=2026-03-31T23:59:59
```

## Seed Data

The project auto-loads sample customers, products, locations, and sales on startup (`DataSeeder`).
