# Thymeleaf Product & Demo Application

A Spring Boot web application built with **Thymeleaf**, **Spring Data JPA**, and **MySQL** featuring a dynamic home page with a server-side addition calculator and a Product Management module supporting full CRUD operations.

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Routes / Endpoints](#routes--endpoints)
- [Running Tests](#running-tests)
- [Contributing](#contributing)
- [License](#license)

## Overview

This project (`com.thymeleaf:demo`) demonstrates server-side HTML rendering with Thymeleaf in Spring Boot (`4.2.1`) on **Java 25**, backed by a **MySQL** database via **Spring Data JPA** and **Hibernate**. It includes:

1. **Home Module (`homeController`)** — Renders a Thymeleaf view (`home.html`) with model attributes and processes form submissions to compute the sum of two numbers.
2. **Product Module (`productController`)** — Manages `product` entities (`id`, `name`, `price`) persisted in MySQL, rendering the product catalog (`product/product.html`) and exposing endpoints to create, update, and delete products.

## Features

- **Server-Side Rendering with Thymeleaf**: Dynamic HTML views (`home.html` and `product/product.html`) styled with custom CSS (`static/css/`).
- **Home Page & Calculator**: Displays sample model data and handles `POST` form submissions to add two integers (`num1` and `num2`).
- **Product CRUD Operations**:
  - View all products stored in MySQL (`GET /product`)
  - Create new products with unique names and prices (`POST /product`)
  - Update existing products by ID (`PUT /product/{id}`)
  - Delete products by ID (`DELETE /product/{id}`)
- **MySQL & JPA Integration**: Automatic schema updates via Hibernate (`ddl-auto=update`) and formatted SQL logging.
- **Lombok Support**: Reduces boilerplate in the `product` entity (`@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`).

## Tech Stack

| Technology | Version / Artifact | Purpose |
| :--- | :--- | :--- |
| **Java** | 25 | Core programming language |
| **Spring Boot** | 4.2.1 (`spring-boot-starter-parent`) | Application framework |
| **Spring Web MVC** | `spring-boot-starter-webmvc` | Web layer and controllers |
| **Thymeleaf** | `spring-boot-starter-thymeleaf` | Server-side HTML template engine |
| **Spring Data JPA** | `spring-boot-starter-data-jpa` | ORM and repository abstraction |
| **Spring JDBC** | `spring-boot-starter-jdbc` | JDBC database connectivity |
| **MySQL Connector/J** | `com.mysql:mysql-connector-j` | MySQL JDBC driver (runtime) |
| **Lombok** | `org.projectlombok:lombok` (`1.18.48`) | Boilerplate code generation |
| **Maven Wrapper** | `./mvnw` / `mvnw.cmd` | Build and dependency management |

## Project Structure

```text
Thymeleaf/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/com/thymeleaf/demo/
│   │   │   ├── controller/
│   │   │   │   ├── homeController.java
│   │   │   │   └── productController.java
│   │   │   ├── entity/
│   │   │   │   └── product.java
│   │   │   ├── repository/
│   │   │   │   └── productRepository.java
│   │   │   └── DemoApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       │   ├── product/
│   │       │   │   └── product.html
│   │       │   └── home.html
│   │       └── application.properties
│   └── test/
│       └── java/com/thymeleaf/demo/
├── HELP.md
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Prerequisites

- **Java Development Kit (JDK) 25** or compatible
- **MySQL Server** running on `localhost:3306`
- **Git** (to clone the repository)
- *Note: No global Maven installation is required; the included Maven Wrapper (`mvnw` / `mvnw.cmd`) handles builds.*

## Getting Started

1. **Clone the repository**

   ```bash
   git clone https://github.com/Anirbank33/Thymeleaf
   cd Thymeleaf
   ```

2. **Create the MySQL database**

   Ensure MySQL is running and create the database configured in `application.properties`:

   ```sql
   CREATE DATABASE IF NOT EXISTS Anirban;
   ```

   Update `src/main/resources/application.properties` with your local MySQL username and password if needed.

3. **Build the project**

   ```bash
   # macOS / Linux
   ./mvnw clean package

   # Windows
   mvnw.cmd clean package
   ```

4. **Run the application**

   ```bash
   # macOS / Linux
   ./mvnw spring-boot:run

   # Windows
   mvnw.cmd spring-boot:run
   ```

5. **Access the application**

   Once started, the server runs on port `9090`:

   - Home page: `http://localhost:9090/`
   - Products page: `http://localhost:9090/product`

## Configuration

The application is configured in `src/main/resources/application.properties`:

```properties
spring.application.name=demo
spring.datasource.url=jdbc:mysql://localhost:3306/Anirban
spring.datasource.username=<your-mysql-username>
spring.datasource.password=<your-mysql-password>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

server.port=9090

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

| Property | Value | Description |
| :--- | :--- | :--- |
| `spring.application.name` | `demo` | Spring Boot application name |
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/Anirban` | MySQL database connection URL |
| `server.port` | `9090` | Embedded server port |
| `spring.jpa.hibernate.ddl-auto` | `update` | Automatically updates DB schema from JPA entities |
| `spring.jpa.show-sql` | `true` | Logs executed SQL statements to the console |
| `spring.jpa.properties.hibernate.format_sql` | `true` | Formats logged SQL statements for readability |

## Routes / Endpoints

| Method | Endpoint | Controller Method | Request Params / Path Variables | Description |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/` | `homeController.homePage` | — | Renders `home.html` with initial model attributes (`names`, `num`) |
| `POST` | `/` | `homeController.homePage` | `num1` (default `0`), `num2` (default `0`) | Computes `num1 + num2` and renders `home.html` with `result` |
| `GET` | `/product` | `productController.showProducts` | — | Fetches all products and renders `product/product.html` |
| `POST` | `/product` | `productController.createProduct` | `name`, `price` | Saves a new product and redirects to `/product` |
| `PUT` | `/product/{id}` | `productController.updateProduct` | `id` (path), `name`, `price` | Updates an existing product; returns `204 No Content` or `404 Not Found` |
| `DELETE` | `/product/{id}` | `productController.deleteProduct` | `id` (path) | Deletes a product by ID; returns `204 No Content` |

## Running Tests

The project includes Spring Boot test starters for Data JPA, JDBC, Thymeleaf, and Web MVC. Run the test suite using the Maven Wrapper:

```bash
# macOS / Linux
./mvnw test

# Windows
mvnw.cmd test
```

## Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "feat: add your feature"`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

## License

This project does not currently specify a license. Contact the repository owner (`Anirbank33`) for usage permissions.
