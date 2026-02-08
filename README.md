# Course Registration REST API

**Spring Boot • JDBC • Design Patterns • SOLID**

---

## A. Project Overview
This project is a **Spring Boot RESTful API** for managing university courses.  
It is the final integration of previous assignments (JDBC + SOLID + OOP) and demonstrates:

- Layered backend architecture  
- REST API design  
- Design patterns implementation  
- Database integration (MySQL)  
- Professional documentation and diagrams  

The system allows creating, updating, retrieving, and deleting courses via HTTP requests.

---

## B. REST API Documentation

**Base URL:**  
`http://localhost:8080/api/courses`

### 1️⃣ GET – Get all courses
**Request:**  
`GET /api/courses`  

**Response example:**
```json
[
  {
    "id": 1,
    "name": "Java Advanced",
    "credits": 5,
    "type": "ONLINE"
  }
]

2️⃣ POST – Create course

Request:
POST /api/courses

Body:

{
  "name": "Spring Boot",
  "credits": 4,
  "instructorId": 1,
  "type": "ONLINE",
  "extra": "udemy.com"
}


Response:
Course created successfully!

3️⃣ PUT – Update course

Request:
PUT /api/courses/{id}

Body:

{
  "name": "Spring Boot Pro",
  "credits": 5,
  "instructorId": 1,
  "type": "ON_CAMPUS",
  "extra": "Room 101"
}

4️⃣ DELETE – Delete course

Request:
DELETE /api/courses/{id}

## C. Design Patterns Used

### Singleton Pattern
**Used in:** `DatabaseConnection`  
**Purpose:**  
- Ensures a single database connection instance  
- Centralized DB configuration  

### Factory Pattern
**Used in:** `CourseFactory`  
**Purpose:**  
- Creates subclasses of `Course`  
- Supports easy extension of new course types  

**Example:**  
- `OnlineCourse`  
- `OnCampusCourse`  

### Builder Pattern
**Used in:** `CourseBuilder`  
**Purpose:**  
- Builds `Course` objects with many parameters  
- Supports fluent API  
- Converts DTO → Entity  

---

## D. Component Principles

- **REP – Reuse/Release Equivalence**  
  Reusable modules: `repository`, `service`, `patterns`, `utils`  

- **CCP – Common Closure Principle**  
  Classes that change together grouped: `controller`, `service`, `repository`  

- **CRP – Common Reuse Principle**  
  Modules depend only on what they use  

---

## E. SOLID & OOP Principles

**Implemented SOLID Principles:**

- **S – Single Responsibility:** Controller / Service / Repository separated  
- **O – Open/Closed:** New course types can be added without modifying logic  
- **L – Liskov Substitution:** `OnlineCourse` & `OnCampusCourse` extend `Course`  
- **I – Interface Segregation:** DTO used for API communication  
- **D – Dependency Injection:** Spring injects Service and Repository  

**OOP Concepts Applied:**

- Inheritance  
- Polymorphism  
- Abstraction  
- Encapsulation


