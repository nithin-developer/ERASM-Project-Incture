# Enterprise Resource Allocation & Skill Management System (ERASM)
**Comprehensive Project Report**

---

## 1. Project Overview
In modern IT service companies, project managers frequently face challenges in finding the right resources with appropriate skills and availability. The **Enterprise Resource Allocation & Skill Management System (ERASM)** is a robust, centralized platform designed to help organizations manage their employees, skills, projects, and resource allocations efficiently.

Built with an enterprise-grade technology stack (Java 17/23, Spring Boot, Spring Security, Hibernate/JPA, and MySQL), ERASM streamlines the entire lifecycle of resource management, moving away from disjointed, manual tracking systems.

### Core Project Objectives Achieved:
- **Core Java**: Applied advanced OOP concepts, utilized Collections effectively, implemented robust custom Exception Handling, and adhered strictly to Java Coding Standards.
- **Database**: Designed a fully normalized database schema, created complex entity relationships (One-to-Many, Many-to-Many), and utilized optimized querying.
- **Hibernate/JPA**: Successfully implemented entity relationships, CRUD operations, and transaction management via Spring Data JPA.
- **Spring Boot**: Developed REST APIs following a layered architecture (Controller, Service, Repository) using DTO (Data Transfer Object) and Mapper patterns.
- **Security**: Implemented authentication and role-based authorization using stateless JWT (JSON Web Tokens).
- **Testing**: Authored comprehensive unit tests utilizing JUnit 5 and Mockito, ensuring critical business logic (e.g., maximum 100% allocation cap) is strictly verified.
- **Industry Practices**: Integrated SLF4J + Logback for professional logging, followed strict Git workflows, maintained clean code principles, and generated detailed documentation.

---

## 2. Problem Statement
Before the implementation of ERASM, the resource management process suffered from several critical inefficiencies:

- **Bench Utilization**: Employees remaining on the "bench" without active allocation, leading to revenue loss.
- **Skill Discovery**: Difficulty in identifying employees with the required skills (e.g., finding an available senior React developer).
- **Visibility**: Lack of centralized visibility into employee competencies, certifications, and availability.
- **Manual Processes**: Resource allocation processes were entirely manual, leading to human errors and double-bookings.
- **Lack of Tracking**: No real-time utilization tracking to see what percentage of an employee's time was already committed.
- **Workflow Gaps**: No structured approval workflow for requesting and allocating resources.

**Solution:** ERASM solves these issues by providing a unified portal featuring a comprehensive skill inventory, real-time allocation percentage tracking, and a state-machine driven approval workflow (`DRAFT` → `SUBMITTED` → `APPROVED` → `REJECTED`) for resource requests.

---

## 3. Database Design
The database (`erasm_project`) is highly normalized to eliminate data redundancy and ensure data integrity. The schema is built around the following core entities:

- **Users & Roles**: Manages system access. Users are mapped to Employees.
- **Employees**: The central entity storing biographical and departmental data.
- **Skills & Certifications**: Global catalogs that are mapped to Employees via junction tables (`EmployeeSkill`).
- **Projects**: Client projects containing budget, timeline, and tech stack details.
- **Resource Requests & Details**: A one-to-many relationship where a Project Manager submits a request for resources, broken down into specific skill requirements.
- **Allocations**: Maps an `Employee` to a `ResourceRequestDetail`, tracking the percentage of time allocated, billability, and status.

---

## 4. ER Diagram

```mermaid
erDiagram
    ROLE ||--o{ EMPLOYEE : "has"
    EMPLOYEE ||--o| USER : "credentials"
    EMPLOYEE ||--o{ EMPLOYEE_SKILL : "possesses"
    SKILL ||--o{ EMPLOYEE_SKILL : "catalog"
    EMPLOYEE ||--o{ CERTIFICATION : "earns"
    EMPLOYEE ||--o{ ALLOCATION : "assigned_to"
    
    PROJECT ||--o{ RESOURCE_REQUEST : "requires"
    RESOURCE_REQUEST ||--o{ RESOURCE_REQUEST_DETAIL : "contains"
    SKILL ||--o{ RESOURCE_REQUEST_DETAIL : "requires"
    
    RESOURCE_REQUEST_DETAIL ||--o{ ALLOCATION : "fulfilled_by"

    EMPLOYEE {
        Long employeeId PK
        String employeeCode
        String employeeName
        String email
        String department
        String designation
    }
    PROJECT {
        Long projectId PK
        String name
        String clientName
        Double budget
        String status
    }
    ALLOCATION {
        Long allocationId PK
        Integer allocationPercentage
        Boolean billable
        String status
    }
    RESOURCE_REQUEST {
        Long requestId PK
        String status
    }
```

---

## 5. API List

ERASM exposes a comprehensive suite of RESTful APIs. All endpoints return standardized JSON structures wrapped in a custom `ApiResponse` envelope.

### 🔐 Authentication APIs
| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new employee and generate user credentials. | Public |
| POST | `/api/auth/login` | Authenticate user and receive a JWT token. | Public |

### 👤 Employee APIs
| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/employees` | Retrieve paginated list of employees. | ADMIN, HR |
| GET | `/api/employees/{id}` | Retrieve specific employee details. | Authenticated |
| POST | `/api/employees` | Create a new employee profile. | ADMIN, HR |
| PUT | `/api/employees/{id}` | Update employee information. | ADMIN, HR |
| DELETE| `/api/employees/{id}` | Delete an employee profile. | ADMIN |

### 💼 Project APIs
| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/projects` | Retrieve all projects (paginated). | Authenticated |
| POST | `/api/projects` | Create a new project. | DELIVERY_MANAGER |
| PUT | `/api/projects/{id}`| Update project details. | DELIVERY_MANAGER |
| DELETE| `/api/projects/{id}`| Delete a project. | ADMIN |

### 📋 Resource Request APIs
| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/resource-requests` | Create a new resource request (`DRAFT`). | DELIVERY_MANAGER |
| PUT | `/api/resource-requests/{id}/submit` | Submit a request for approval. | DELIVERY_MANAGER |
| PUT | `/api/resource-requests/{id}/approve` | Approve a resource request. | RESOURCE_MANAGER |
| PUT | `/api/resource-requests/{id}/reject` | Reject a resource request. | RESOURCE_MANAGER |

### 🎯 Allocation APIs
| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/api/allocations` | List all allocations. | Authenticated |
| POST | `/api/allocations` | Allocate an employee to an approved request. | RESOURCE_MANAGER |
| PUT | `/api/allocations/{id}/reallocate`| Adjust allocation percentage. | RESOURCE_MANAGER |
| PUT | `/api/allocations/{id}/release` | Release an employee to the bench. | RESOURCE_MANAGER |
| GET | `/api/allocations/utilization/{id}`| Get current bench vs allocated %. | Authenticated |

---

## 6. Test Cases

A robust unit testing strategy was implemented utilizing **JUnit 5** and **Mockito**. The tests isolate the service layer from the database, ensuring business logic executes perfectly across various edge cases.

### `AuthServiceTest`
1. `shouldRegisterSuccessfully()`: Verifies a new employee and user can be registered.
2. `shouldLoginSuccessfully()`: Verifies JWT token generation upon valid credentials.
3. `shouldThrowWhenEmailAlreadyExists()`: Ensures duplicate emails are rejected.
4. `shouldThrowWhenRoleNotFound()`: Ensures invalid roles throw exceptions.

### `EmployeeServiceTest`
5. `shouldReturnEmployee()`: Verifies successful retrieval of employee details.
6. `shouldDeleteEmployee()`: Verifies successful deletion of an employee profile.
7. `shouldThrowWhenEmployeeNotFound()`: Verifies custom exception handling for missing records.

### `ProjectServiceTest`
8. `shouldCreateProject()`: Verifies successful project instantiation and saving.
9. `shouldUpdateProject()`: Verifies updates to project parameters (budget, timeline).
10. `shouldDeleteProject()`: Verifies successful deletion.
11. `shouldThrowWhenDuplicateProject()`: Ensures project names remain unique.

### `ResourceRequestServiceTest`
12. `shouldSubmitRequest()`: Verifies state transition from `DRAFT` to `SUBMITTED`.
13. `shouldApproveRequest()`: Verifies state transition from `SUBMITTED` to `APPROVED`.
14. `shouldRejectRequest()`: Verifies state transition from `SUBMITTED` to `REJECTED`.
15. `shouldThrowWhenApprovingNonSubmittedRequest()`: Ensures a `DRAFT` request cannot bypass the `SUBMITTED` state directly to `APPROVED`.

### `AllocationServiceTest`
16. `shouldAllocateEmployee()`: Verifies successful allocation and deduction of available count.
17. `shouldReleaseEmployee()`: Verifies successful release back to the bench.
18. `shouldReturnUtilization()`: Verifies accurate calculation of bench vs. allocated percentage.
19. `shouldThrowWhenAllocationExceeds100Percent()`: **CRITICAL**: Ensures an employee cannot be allocated beyond 100% bandwidth.
20. `shouldThrowWhenAllResourcesAlreadyAllocated()`: Ensures a request cannot over-allocate beyond its required head count.

---

## 7. Screenshots

*(Replace the placeholder URLs with actual screenshots of your application, Postman tests, or Swagger UI)*

### 1. Database Schema Execution
![Database Schema Placeholder](https://via.placeholder.com/800x400.png?text=Database+Schema+Execution+Screenshot)
*Caption: Successful execution of the MySQL database schema and table creation.*

### 2. JWT Authentication (Postman)
![Postman Login Placeholder](https://via.placeholder.com/800x400.png?text=Postman+Login+API+Screenshot)
*Caption: Hitting the `/api/auth/login` endpoint and receiving the JWT Bearer token.*

### 3. Resource Allocation API (Postman)
![Postman Allocation Placeholder](https://via.placeholder.com/800x400.png?text=Postman+Allocation+API+Screenshot)
*Caption: Successfully allocating an employee to a project with a 50% bandwidth constraint.*

### 4. Maven Surefire HTML Test Report
![Test Report Screenshot](https://via.placeholder.com/800x400.png?text=Maven+Surefire+HTML+Test+Report)
*Caption: HTML output from the Maven Surefire plugin showing 21 successful tests with 100% pass rate.*
