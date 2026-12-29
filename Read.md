#  E-Commerce API - Capstone 3)

## Overview
This project is a Java and Spring Boot API (ECommerceApplication) for a clothing store, connected to a MySQL database. 
I built it to handle core store data like categories and products—letting you view, add, update, and delete items through REST endpoints.
I tested everything in Insomnia and double-checked the results directly in MySQL Workbench to make sure the data lines up.

## Tech Stack
- Java 17
- Spring Boot
- MySQL
- Maven
- Insomnia (for API testing) //checking endpoints

## Setup & Installation
//1. Clone the repository.
2. Run the database script in MySQL Workbench to create and send to the database.
3. Update `src/main/resources/application.properties` with your MySQL credentials.
4. Run `ECommerceApplication` in IntelliJ IDEA (starts on `http://localhost:8080`).

## API Endpoints
### Categories
- `GET /categories` – Get all categories (`200 OK`)
- `GET /categories/{id}` – Get a category by ID (`200 OK , `404 NOT FOUND`)
- `GET /categories/{id}/products` – Get all products in a category  (`200 OK , `404 NOT FOUND`)
- `POST /categories` – Create a new category (`201 CREATED`)
- `PUT /categories/{id}` – Update a category (`200 OK`, `204 NO CONTENT`, `404 NOT FOUND`)
- `DELETE /categories/{id}` – Delete a category (`204 NO CONTENT`, `404 NOT FOUND`) 

### Products
- (List the product endpoints you verified in Insomnia here)

## Features / Notes
- Mention anything worth highlighting (e.g., REST status codes verified: `200`, `201`, `204`, `404`, and MySQL verification).