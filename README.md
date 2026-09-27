# Course CRUD Application

A simple **Course Management REST API** built using **Java and Spring Boot**.
This project demonstrates the basic CRUD operations — Create, Read, Update, and Delete — using Spring Boot, Spring Data JPA, and MySQL.

## 🚀 Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* REST API
* IntelliJ IDEA
* Postman

## 📌 Features

* Create a new course
* Get a course by ID
* Get all courses
* Update an existing course
* Delete a course
* DTO-based request and response
* Entity-DTO mapping
* Exception handling for resources not found
* RESTful API endpoints

## 🏗️ Project Structure

```text
src
└── main
    └── java
        └── com.springbootpractice.crud
            ├── controller
            │   └── CourseController.java
            │
            ├── dto
            │   └── CourseDto.java
            │
            ├── entity
            │   └── Course.java
            │
            ├── exception
            │   └── ResourceNotFoundException.java
            │
            ├── mapper
            │   └── CourseMapper.java
            │
            ├── repository
            │   └── CourseRepository.java
            │
            ├── service
            │   ├── ICourseService.java
            │   └── CourseServiceImpl.java
            │
            └── CrudApplication.java
```

## 🔄 Application Flow

```text
Client
   ↓
CourseController
   ↓
ICourseService
   ↓
CourseServiceImpl
   ↓
CourseRepository
   ↓
MySQL Database
```

The application uses **constructor-based dependency injection** to inject the required dependencies.

## 🔗 API Endpoints

Base URL:

```text
http://localhost:8081/api/v1/courses
```

### 1. Home

```http
GET /home
```

Example:

```text
GET http://localhost:8081/api/v1/courses/home
```

Response:

```text
Hi!!! There from Home
```

### 2. Create Course

```http
POST /add
```

Example:

```text
POST http://localhost:8081/api/v1/courses/add
```

Request Body:

```json
{
  "name": "Java Spring Boot",
  "description": "Learn Spring Boot and REST APIs",
  "price": 4999
}
```

### 3. Get Course By ID

```http
GET /{id}
```

Example:

```text
GET http://localhost:8081/api/v1/courses/1
```

### 4. Get All Courses

```http
GET /all
```

Example:

```text
GET http://localhost:8081/api/v1/courses/all
```

### 5. Update Course

```http
PUT /{id}
```

Example:

```text
PUT http://localhost:8081/api/v1/courses/1
```

Request Body:

```json
{
  "name": "Advanced Java Spring Boot",
  "description": "Advanced Spring Boot and REST APIs",
  "price": 5999
}
```

### 6. Delete Course

```http
DELETE /{id}
```

Example:

```text
DELETE http://localhost:8081/api/v1/courses/1
```

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE course_db;
```

Configure the database connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/course_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

Replace `your_password` with your MySQL password.

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone <your-github-repository-url>
```

### 2. Open the project

Open the project in **IntelliJ IDEA**.

### 3. Configure MySQL

Make sure MySQL is running and update the database configuration in `application.properties`.

### 4. Run the application

Run:

```text
CrudApplication.java
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8081
```

## 🧪 Testing

The APIs can be tested using **Postman**.

Example CRUD flow:

```text
POST   → Create Course
GET    → Read Course
PUT    → Update Course
DELETE → Delete Course
```

## 📚 Concepts Covered

This project demonstrates:

* Spring Boot REST APIs
* CRUD operations
* Controller-Service-Repository architecture
* Dependency Injection
* Constructor Injection
* Spring Data JPA
* Hibernate
* MySQL integration
* DTOs
* Entity-DTO mapping
* Exception handling
* HTTP methods and status codes
* `ResponseEntity`
* REST API design

## 📈 Future Improvements

Possible improvements for this project:

* Add Spring Security and JWT authentication
* Add request validation
* Add pagination and sorting
* Add Swagger/OpenAPI documentation
* Add unit and integration tests
* Add Docker support
* Add CI/CD pipeline
* Add frontend using React

## 👨‍💻 Author

**Ayush Jha**

GitHub: `https://github.com/ayushjha-aj23`

LinkedIn: `https://linkedin.com/in/ayush-jha-ab0926195`
