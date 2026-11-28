# Student API Management

A REST-style CRUD API built using Java Servlets, JDBC, MySQL, Maven, and Apache Tomcat. This project implements student management operations without using Spring Boot, to understand how backend APIs work internally.

## Features

- Add a new student
- Retrieve all students
- Retrieve a student by ID
- Update student details
- Delete a student
- Database connectivity using JDBC
- SQL queries using PreparedStatement

## Tech Stack

- Java 17
- Jakarta Servlets
- JDBC
- MySQL
- Maven
- Apache Tomcat 10
- Postman

## Architecture

```text
Postman (Client)
       |
       v
Apache Tomcat
       |
       v
StudentServlet
       |
       v
StudentService
       |
       v
DBConnector (JDBC)
       |
       v
MySQL Database
```

## API Endpoints

Base URL:

`http://localhost:8080/studentAPIManagement/students`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a student |
| GET | `/students` | Retrieve all students |
| GET | `/students?id=1` | Retrieve student by ID |
| PUT | `/students` | Update student details |
| DELETE | `/students?id=1` | Delete a student |

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE studentapi;
USE studentapi;
```

Create the students table:

```sql
CREATE TABLE students (
    id INT,
    name VARCHAR(15),
    email VARCHAR(20),
    branch VARCHAR(5)
);
```

Configure your MySQL credentials in `DBConnector.java` before running the project.

## How to Run

1. Clone the repository.
2. Configure the MySQL database and credentials.
3. Build the project using Maven.
4. Deploy the generated WAR file to Apache Tomcat.
5. Start the Tomcat server.
6. Test the endpoints using Postman.

## Learning Outcomes

- Understanding Servlet lifecycle and HTTP request handling
- Implementing CRUD operations
- Connecting Java applications to MySQL using JDBC
- Understanding separation of concerns using Model and Service layers
- Handling HTTP methods in backend APIs
- Deploying a Java web application using Tomcat

## Future Improvements

- Input validation
- Better exception handling
- Proper HTTP status codes
- JSON request and response handling
- Implementing the same application using Spring Boot

---

**Built as a backend learning project using Java Servlets and JDBC.**

## Screenshots

### Project Structure
![Project Structure](screenshots/project-structure.png)

### Create Student – POST
![POST Student](screenshots/post-student.png)

### Retrieve Students – GET
![GET Students](screenshots/get-students.png)