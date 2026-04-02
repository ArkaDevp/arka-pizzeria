
# 🍕 Arka Pizzeria API

Welcome to the Arka Pizzeria API! This project is a robust RESTful API built with Spring Boot, designed to manage a pizzeria's operations, including pizza catalog, customer orders, and secure user authentication.

## ✨ Features

*   **Pizza Management**:
    *   Browse all pizzas with pagination.
    *   Retrieve specific pizza details by ID.
    *   Filter available pizzas with pagination and sorting.
    *   Search available pizzas by name or description.
    *   Find the cheapest pizzas below a certain price.
    *   **Admin-only**: Create, update, and delete pizzas from the menu.
*   **Order Management**:
    *   Create new orders with multiple pizza items.
    *   Retrieve all orders.
    *   Retrieve orders by customer ID (Admin-only).
    *   View orders placed today.
    *   Filter orders by delivery method (e.g., delivery, carryout).
*   **Customer Management**:
    *   Customers are integrated into the order system.
*   **Secure Authentication & Authorization**:
    *   User login via username and password.
    *   JSON Web Token (JWT) based authentication for stateless API security.
    *   Role-based authorization (`ADMIN`, `CUSTOMER`) to control access to specific endpoints.
    *   Password hashing using BCrypt.
*   **Data Validation**: Robust input validation for all DTOs using Jakarta Validation.
*   **Transactional Operations**: Ensures data consistency for complex operations like order creation.

## 🚀 Technologies Used

*   **Spring Boot**: The foundation of the application, providing rapid development and a powerful ecosystem.
*   **Spring Data JPA**: For seamless interaction with the relational database.
*   **MySQL**: The chosen relational database for data storage.
*   **Spring Security**: Comprehensive security framework for authentication and authorization.
*   **JWT (JSON Web Tokens)**: For secure, stateless API authentication.
*   **Lombok**: Reduces boilerplate code for entities and DTOs.
*   **Jakarta Validation**: For declarative data validation.
*   **Maven**: Dependency management and build automation.

## 📦 Project Structure

The project follows a standard layered architecture:

src/main/java/com/arka/pizzeria ├── persistence             # Data layer: Entities, DTOs, Repositories, Mappers │   ├── dtos                # Data Transfer Objects for request/response │   ├── entity              # JPA Entities representing database tables │   ├── repository          # Spring Data JPA repositories for data access │   └── mapper              # (Implicit/Planned) For mapping entities to DTOs and vice-versa ├── service                 # Business logic layer ├── utility                 # Utility classes (e.g., custom exceptions) └── web                     # Web layer: Controllers, Security Configuration ├── config              # Spring Security configuration, JWT utilities └── controller          # REST API endpoints
## 🛠️ Setup and Installation

Follow these steps to get your development environment up and running.

### Prerequisites

*   **Java 17+** (or compatible JDK)
*   **Maven 3.6+**
*   **MySQL Server** (version 8.0 recommended)

### 1. Clone the Repository

1.  **Create a MySQL Database**:
  
Configure application.properties: Open src/main/resources/application.properties and update the database connection details if necessary.
Kotlin
2.  **Configure `application.properties`**:
    Open `src/main/resources/application.properties` and update the database connection details if necessary.
The spring.jpa.hibernate.ddl-auto=update property will automatically create the necessary tables (users, user_role, customers, pizzas, pizza_order, order_items) when the application starts.
3. Build and Run the Application
```bash
mvn clean install mvn spring-boot:run
Kotlin
    The `spring.jpa.hibernate.ddl-auto=update` property will automatically create the necessary tables (`users`, `user_role`, `customers`, `pizzas`, `pizza_order`, `order_items`) when the application starts.

### 3. Build and Run the Application

Response: If successful, you will receive a 200 OK response with a Bearer token in the Authorization header.
Kotlin
The application will start on `http://localhost:8080`. All API endpoints will be accessible under the `/api` path (e.g., `http://localhost:8080/api/pizzas`).

## 🔑 Authentication and Authorization

This API uses JWT for authentication.

### 1. Login

Send a `POST` request to `/api/auth/login` with your username and password.

**Request Body (JSON):**
2. Accessing Protected Endpoints
Include the obtained JWT in the Authorization header of subsequent requests:
Kotlin
**Response:**
If successful, you will receive a `200 OK` response with a `Bearer` token in the `Authorization` header.
Example with curl:
Kotlin
### 2. Accessing Protected Endpoints

Include the obtained JWT in the `Authorization` header of subsequent requests:
🌐 API Endpoints
Here's a summary of the main API endpoints. Remember to prefix all paths with /api.
Authentication
•
POST /api/auth/login
◦
Description: Authenticates a user and returns a JWT.
◦
Roles: Public
Pizza Endpoints
•
GET /api/pizzas
◦
Description: Get all pizzas with pagination.
◦
Query Params: page (default 0), size (default 10)
◦
Roles: ADMIN, CUSTOMER
•
GET /api/pizzas/{id}
◦
Description: Get a pizza by its ID.
◦
Roles: ADMIN, CUSTOMER
•
GET /api/pizzas/availables
◦
Description: Get all available pizzas with pagination and sorting.
◦
Query Params: page (default 0), size (default 10), sortedBy (default "price")
◦
Roles: ADMIN, CUSTOMER
•
GET /api/pizzas/name/{name}
◦
Description: Get available pizzas by name (case-insensitive).
◦
Roles: ADMIN, CUSTOMER
•
GET /api/pizzas/with/{description}
◦
Description: Get available pizzas by description (case-insensitive).
◦
Roles: ADMIN, CUSTOMER
•
GET /api/pizzas/cheapest/{price}
◦
Description: Get the top 3 cheapest available pizzas less than or equal to a given price.
◦
Roles: ADMIN, CUSTOMER
•
POST /api/pizzas
◦
Description: Create a new pizza.
◦
Roles: ADMIN
•
PUT /api/pizzas/{id}
◦
Description: Update an existing pizza.
◦
Roles: ADMIN
•
DELETE /api/pizzas/{id}
◦
Description: Delete a pizza by its ID.
◦
Roles: ADMIN
Order Endpoints
•
POST /api/orders
◦
Description: Create a new order.
◦
Roles: ADMIN, CUSTOMER
•
GET /api/orders
◦
Description: Get all orders.
◦
Roles: ADMIN (or ADMIN, CUSTOMER if you want customers to see their own orders)
•
GET /api/orders/customer/{id}
◦
Description: Get orders by customer ID.
◦
Roles: ADMIN
•
GET /api/orders/today
◦
Description: Get all orders placed today.
◦
Roles: ADMIN
•
GET /api/orders/outside
◦
Description: Get orders with method 'D' (Delivery) or 'C' (Carryout).
◦
Roles: ADMIN
🛡️ Security Configuration Details
The SecurityConfig.java file defines the security rules:
•
/api/auth/** is publicly accessible for login.
•
GET /api/pizzas/** is accessible to ADMIN and CUSTOMER roles.
•
POST, PUT, DELETE operations on /api/pizzas/** are restricted to ADMIN role.
•
POST /api/orders is accessible to ADMIN and CUSTOMER roles.
•
All other /api/orders/** endpoints (e.g., GET /api/orders, GET /api/orders/customer/{id}) are restricted to ADMIN role.
•
All other requests require authentication.
•
CSRF protection is disabled (common for stateless APIs).
•
CORS is enabled with default settings.
•
Session management is stateless (essential for JWT).
•
JWTFilter is applied before UsernamePasswordAuthenticationFilter to validate JWTs.
💡 Potential Improvements & Future Work
•
OpenAPI/Swagger Documentation: Integrate Springdoc OpenAPI to automatically generate API documentation.
•
Global Exception Handling: Implement @ControllerAdvice for more graceful error responses (e.g., 404 for EntityNotFoundException).
•
User Registration: Add an endpoint for new user registration.
•
Customer Endpoints: Implement CRUD operations for CustomerEntity.
•
More Granular Roles: Define more specific permissions (e.g., READ_PIZZA, CREATE_PIZZA) instead of broad roles.
•
Testing: Add comprehensive unit and integration tests.
•
Dockerization: Containerize the application using Docker.
•
Deployment: Set up CI/CD for automated deployment.
Made with ❤️ by Arka
