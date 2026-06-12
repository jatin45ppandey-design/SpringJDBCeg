# Spring JDBC Student Application

## Overview
This is a Spring Boot application that demonstrates how to implement database operations using Spring JDBC and PostgreSQL. The project follows a standard multi-layer architecture consisting of a Model, Service, and Repository. 

This project covers key Spring JDBC concepts including project setup, repository creation, `JdbcTemplate` usage, and custom `RowMapper` implementations.

## Technologies & Dependencies
*   **Java**
*   **Spring Boot**
*   **Maven**
*   **Spring Boot Starter JDBC**: Provides the necessary dependencies for Spring JDBC operations.
*   **PostgreSQL Driver**: Version `42.7.11` is used to connect the application to a PostgreSQL database.

## Configuration
The database connection is configured in the `application.properties` file:
*   **Driver**: `org.postgresql.Driver`
*   **URL**: `jdbc:postgresql://localhost:5432/postgres`
*   **Username**: `postgres`
*   **Password**: `2501`

*(Note: The database requires initial schema and data configurations, typically handled via `schema.sql` and `data.sql` files).*

## Project Structure

### 1. Model (`Student.java`)
The `Student` class represents the data entity. 
*   It is annotated with `@Component` and uses a `@Scope("prototype")` definition.
*   It contains standard fields: `age`, `rollNo`, and `name` along with their corresponding getter and setter methods.

### 2. Service Layer (`StudentService.java`)
The `StudentService` class manages the application's business logic.
*   It is marked with the `@Service` annotation.
*   It uses `@Autowired` via a setter method to inject the `StudentRepos` dependency.
*   It exposes methods to add a student (`addStudent`) and fetch all students (`getStudents`).

### 3. Repository Layer (`StudentRepos.java`)
The `StudentRepos` class handles direct database interactions.
*   It implements a `findAll` method that executes the SQL query `select * from student`.
*   It utilizes a custom `RowMapper<Student>` implementation to map the `ResultSet` rows to `Student` objects by extracting the `age`, `rollNo`, and `name` columns.
*   It returns the query results using `jdbc.query(sql, mapper)`.

### 4. Application Entry Point (`SpringJdbcCegApplication.java`)
The main Spring Boot application class.
*   It bootstraps the application and retrieves the `ApplicationContext`.
*   It retrieves a `Student` bean, sets its properties (e.g., Name: Jatin, Age: 21, Roll No: 135), and passes it to the `StudentService` to be added.
*   It subsequently fetches the list of all students from the database and prints them to the console.

## Running the Application
When the application is executed, it successfully connects to the HikariPool data source, performs the database operations, prints the retrieved records to the console, and gracefully shuts down.
