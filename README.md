# Product Management System

## Description
This is a REST API application built with Spring Boot that provides comprehensive product management functionality. It allows users to perform CRUD (Create, Read, Update, Delete) operations on products, making it suitable for inventory management, e-commerce platforms, or any system requiring product data handling.

## Features
- **Create Product**: Add new products to the system
- **Read Products**: Retrieve all products or a specific product by ID
- **Update Product**: Modify existing product details
- **Delete Product**: Remove products from the system
- **RESTful API**: Follows REST principles for easy integration
- **Database Integration**: Uses MySQL for persistent data storage
- **Spring Boot Framework**: Leverages Spring Boot for rapid development and configuration

## Tech Stack
- **Backend**: Java 17, Spring Boot 3.5.7
- **Database**: MySQL
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven
- **Web Framework**: Spring Web

## Prerequisites
Before running this application, ensure you have the following installed:
- Java 17 or higher
- Maven 3.6+
- MySQL Server
- Git (for cloning the repository)

## Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd REST_API
   ```

2. **Database Setup**:
   - Create a MySQL database named `rest_db`
   - Update the database credentials in `src/main/resources/application.properties` if necessary:
     ```
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

4. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8081`.

## Usage
Once the application is running, you can interact with the API using tools like Postman, curl, or any HTTP client.

### API Endpoints

#### Get Welcome Message
- **GET** `/api/all`
- **Description**: Returns a welcome message
- **Response**: `"Welcome"`

#### Create a Product
- **POST** `/api/product`
- **Description**: Creates a new product
- **Request Body**:
  ```json
  {
    "name": "Product Name",
    "price": 99.99,
    "quantity": 10
  }
  ```
- **Response**: Created product object

#### Get All Products
- **GET** `/api/products`
- **Description**: Retrieves all products
- **Response**: Array of product objects

#### Get Product by ID
- **GET** `/api/products/{id}`
- **Description**: Retrieves a specific product by ID
- **Parameters**: `id` (Long) - Product ID
- **Response**: Product object or 404 if not found

#### Update Product
- **PUT** `/api/products/{id}`
- **Description**: Updates an existing product
- **Parameters**: `id` (Long) - Product ID
- **Request Body**: Updated product data
- **Response**: Updated product object

#### Delete Product
- **DELETE** `/api/products/{id}`
- **Description**: Deletes a product by ID
- **Parameters**: `id` (Long) - Product ID
- **Response**: Success message

## Database Schema
The application uses a `product` table with the following structure:
- `id` (BIGINT, Primary Key, Auto-increment)
- `name` (VARCHAR, Not Null)
- `price` (DOUBLE, Not Null)
- `quantity` (INT, Not Null)

## Configuration
Key configuration properties in `application.properties`:
- `server.port=8081`: Application port
- `spring.datasource.url`: MySQL connection URL
- `spring.jpa.hibernate.ddl-auto=update`: Auto-creates/updates database schema
- `spring.jpa.show-sql=true`: Logs SQL queries

## Testing
Run the tests using:
```bash
mvn test
```

## Contributing
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request


