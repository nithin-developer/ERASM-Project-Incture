# SpringERASM 🚀

**Enterprise Resource Allocation and Skill Management System**

A robust, enterprise-grade backend application built with **Spring Boot** to manage employee skills, track client projects, and streamline the resource allocation workflow. 

---

## 🌟 Key Features
- **Secure Authentication & Authorization**: Stateless JWT (JSON Web Tokens) based security. Includes robust Role-Based Access Control (Admin, Employee, Resource Manager, Delivery Manager, Auditor).
- **Employee & Profile Management**: Comprehensive CRUD operations for managing employee details, departments, designations, and contacts.
- **Skill & Certification Tracking**: Map skills and certifications to employees to easily find the right talent for the right project.
- **Project Management**: Track and manage client projects, technology stacks, budgets, and timelines from inception to completion.
- **Resource Request Workflow**: State-machine driven resource request system (`DRAFT` → `SUBMITTED` → `APPROVED` → `REJECTED`).
- **Smart Allocation Engine**: Advanced allocation logic ensuring employees are not over-allocated (>100%). Includes real-time utilization metrics (bench vs. allocated percentage).
- **Comprehensive Logging**: Full SLF4J + Logback integration ensuring robust audit trails (INFO, WARN, ERROR) without leaking sensitive PII or credentials.

---

## 🛠️ Technology Stack
- **Language**: Java 17+ (Compatible with JDK 23)
- **Framework**: Spring Boot 3.x
- **Security**: Spring Security, JWT
- **Persistence**: Spring Data JPA, Hibernate
- **Database**: MySQL 8.0
- **Testing**: JUnit 5, Mockito
- **Build Tool**: Maven
- **Utilities**: Lombok, SLF4J, Logback

---

## 📁 Project Structure

The codebase strictly follows a multi-tier, domain-driven design structure:

```
src/main/java/com/demo/spring_erasm/
│
├── config/         # Application configuration files (Security, Beans)
├── controller/     # REST API Endpoints (Presentation Layer)
├── dto/            # Data Transfer Objects for API requests/responses
├── entity/         # JPA Domain Models (Database tables)
├── enums/          # Enumerations for roles and statuses
├── exception/      # Custom Exceptions and GlobalExceptionHandler (@RestControllerAdvice)
├── repository/     # Spring Data JPA Repositories (Data Layer)
├── security/       # JWT Filters, Authentication Entry Points, and User Details
├── service/        # Core Business Logic
└── utils/          # Helper classes (SecurityUtils, ApiResponse)
```

---

## ⚙️ Local Setup Details

### Prerequisites
Before you begin, ensure you have met the following requirements:
- **Java Development Kit (JDK)** installed (17 or higher).
- **Maven** installed (or use the provided Maven wrapper `./mvnw`).
- **MySQL Server** installed and running on default port `3306`.

### 1. Clone the repository
```bash
git clone https://github.com/your-username/SpringERASM.git
cd SpringERASM
```

### 2. Configure the Database
Create a database in MySQL. You can use the provided `db_script.sql` or run the following:
```sql
CREATE DATABASE erasm_project;
```
Update your `src/main/resources/application.properties` file with your credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/erasm_project
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Build the Application
Use Maven to clean and build the project, bypassing tests if necessary:
```bash
./mvnw clean install -DskipTests
```

### 4. Run the Application
Start the Spring Boot server:
```bash
./mvnw spring-boot:run
```
The application will start on `http://localhost:8080`.

---

## 🔌 API Endpoints Reference

Below is a high-level summary of the available REST APIs. 
*(Note: All endpoints except `/api/auth/**` require a valid JWT `Bearer` token in the `Authorization` header).*

### 🔐 Authentication (`/api/auth`)
- `POST /register`: Register a new user/employee and generate a profile.
- `POST /login`: Authenticate credentials and receive a JWT token.

### 👤 Employees (`/api/employees`)
- `GET /`: Retrieve a paginated list of all employees.
- `GET /{id}`: Retrieve specific employee details.
- `POST /`: Create a new employee manually.
- `PUT /{id}`: Update employee details.
- `DELETE /{id}`: Delete an employee.

### 💼 Projects (`/api/projects`)
- `GET /`: Retrieve all projects (paginated).
- `GET /{id}`: Retrieve specific project details.
- `POST /`: Create a new client project.
- `PUT /{id}`: Update project details/status.
- `DELETE /{id}`: Delete a project.

### 🛠️ Skills & Certifications (`/api/skills`, `/api/certifications`, `/api/employee-skills`)
- CRUD endpoints to manage the global skill/certification catalogs.
- Map and track specific skills/certifications against individual employees.

### 📋 Resource Requests (`/api/resource-requests`)
- `POST /`: Create a new resource request (`DRAFT`).
- `PUT /{id}/submit`: Move request to `SUBMITTED`.
- `PUT /{id}/approve`: Move request to `APPROVED` (Resource Manager only).
- `PUT /{id}/reject`: Move request to `REJECTED`.

### 🎯 Allocations (`/api/allocations`)
- `POST /`: Allocate an employee to a project (requires an `APPROVED` request).
- `PUT /{id}/reallocate`: Modify an existing allocation percentage.
- `PUT /{id}/release`: Release an employee from a project (Bench).
- `GET /utilization/{employeeId}`: View the current allocation percentage vs. bench percentage for an employee.

### 📊 Reports (`/api/reports`)
- Comprehensive reporting endpoints for management (project statuses, bench reports, etc.).

---

## 🧪 Testing

The project includes a comprehensive suite of unit tests utilizing **JUnit 5** and **Mockito**. The tests cover critical state-machine transitions and allocation constraint logic (ensuring max 100% allocation).

To run the entire test suite:
```bash
./mvnw test
```

### 📊 Generating the HTML Test Report
We utilize the `maven-surefire-report-plugin` to generate beautiful, readable HTML test reports.
```bash
./mvnw test surefire-report:report
```
Once the build completes, view the detailed report in your browser by opening:
`target/reports/surefire.html`

---

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!

1. Fork the project.
2. Create your feature branch (`git checkout -b feature/AmazingFeature`).
3. Commit your changes (`git commit -m 'feat: add AmazingFeature'`).
4. Push to the branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

---

## 📄 License
This project is licensed under the MIT License.
