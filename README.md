#  E-Commerce API - Capstone 3

## Overview
This project is a Java and Spring Boot API (ECommerceApplication) for a clothing store, connected to a MySQL database. 
I built it to handle core store data like categories and products—letting you view, add, update, and delete items through REST endpoints.
I tested everything in Insomnia and double-checked the results directly in MySQL Workbench to make sure the data lines up.

## Tech Stack
- Java 17
- Spring Boot
- MySQL
- Maven
- Insomnia (for API testing) 

## Setup & Installation (How to run)
1. Clone the repository. 
2. Run create_database_clothingstore.sql in MySQL Workbench to create and send to the database.
3. Update `src/main/resources/application.properties` with your MySQL credentials.
4. Run `ECommerceApplication` in IntelliJ IDEA (starts on `http://localhost:8080`).

## API Endpoints
### Categories
- `GET /categories` – Get all categories (`200 OK`)
- `GET /categories/{categoryId}` – Get a category by ID (`200 OK `, `404 NOT FOUND`)
- `GET /categories/{categoryId}/products` – Get all products in a category  (`200 OK , `404 NOT FOUND`)
- `POST /categories` – Create a new category (`201 CREATED`)
- `PUT /categories/{categoryId}` – Update a category (`200 OK`, `204 NO CONTENT`, `404 NOT FOUND`)
- `DELETE /categories/{categoryId}` – Delete a category (`204 NO CONTENT`, `404 NOT FOUND`) 

### Products
- `GET /products` – Get all products, with optional `cat`, `minPrice`, and `maxPrice` filters (`200 OK`)
- `POST /products` – Create a new product as `ADMIN` (`201 CREATED`, `401`/`403` if unauthorized)
- `PUT /products/{productId}` – Update a product in place as `ADMIN` (`200 OK`, `204 NO CONTENT`, `401`/`403` if unauthorized)
- `DELETE /products/{productId}` – Delete a product as `ADMIN` (`204 NO CONTENT`, `404 NOT FOUND`, `401`/`403` if unauthorized)

### Authentication 
- `POST / products`, `PUT / products/{productId}`, `DELETE /products/{productId}` - Requires a Bearer Token for Authentication 
- `POST / categories`, `PUT / categories/{categoryId}`, `DELETE /categories/{categorId}` - Requires a Bearer Token for Authentication

## Features / Notes

- **REST API & Auth**: Spring Boot CRUD on port `8080` (`CategoriesController`, `ProductService.search` with `cat`, `minPrice`, `maxPrice`), JWT `/register` & `/login`, and `ADMIN` role rules.
- **HTTP Status Codes (Insomnia)**: Verified `200`, `201`, `204`, `403`, and `404`.
- **MySQL Checks**: Verified `clothingstore` tables, row counts, foreign keys/orphans, `hashed_passwords`, and category `2` (`Bottoms`) recovery.
- **Bug Fix & UI Check**: Removed the `isFeatured` filter in `ProductService.search` and matched DevTools Network counts to SQL (`cat=3&maxPrice=58`).

### Current Status 
- **Completed (Phases 1–2):** Auth (`/register`, `/login`), Categories CRUD, Products CRUD & filtering (`cat`, `minPrice`, `maxPrice`).
- **In Progress (Phase 3):** Shopping Cart endpoints (`ShoppingCartService` and `ShoppingCartController`).
- **Planned (Phase 4):** Orders / Checkout endpoints (not yet implemented).

## Storefront Walkthrough
[Storefront Walkthrough / Frontend Repo](https://github.com/saniyaclarke/ecommerce-clothing-frontend)


![img.png](img.png)






## Project Structure
```text
capstone-starter-files/
├───capstone-api-starter/
│   ├───database/
│   ├───src/
│   │   ├───main/
│   │   │   ├───java/
│   │   │   │   └───org/
│   │   │   │       └───yearup/
│   │   │   │           ├───controllers/
│   │   │   │           ├───models/
│   │   │   │           │   └───authentication/
│   │   │   │           ├───repository/
│   │   │   │           ├───security/
│   │   │   │           │   └───jwt/
│   │   │   │           └───service/
│   │   │   └───resources/
│   │   │       └───static/
│   │   └───test/
│   │       ├───java/
│   │       │   └───org/
│   │       │       └───yearup/
│   │       │           └───repository/
│   │       └───resources/
│   └───pom.xml
└───capstone-web-applications/
└───capstone-client-clothingstore/
├───css/
│   └───lib/
├───images/
│   └───products/
├───js/
│   ├───lib/
│   └───services/
└───templates/
```