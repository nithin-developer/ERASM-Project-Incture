# SpringERASM 🚀
**Enterprise Resource Allocation and Skill Management System**

A robust, enterprise-grade backend application built with **Spring Boot** to manage employee skills, project allocations, and resource requests efficiently. 

---

## 🌟 Features
- **User Authentication & Authorization**: Secure login and registration using JWT (JSON Web Tokens) and Spring Security. Role-based access control (Admin, Employee, etc.).
- **Employee Management**: Comprehensive CRUD operations for managing employee profiles, skills, and department details.
- **Project Management**: Track and manage client projects, budgets, and timelines.
- **Resource Requests**: Workflow-driven resource request system (`DRAFT` → `SUBMITTED` → `APPROVED` → `REJECTED`).
- **Allocation Engine**: Smart allocation logic ensuring employees are not over-allocated (>100%), with real-time utilization tracking (bench vs. allocated percentage).

---

## 🛠️ Technology Stack
- **Language**: Java 23
- **Framework**: Spring Boot 3.x
- **Security**: Spring Security, JWT
- **Persistence**: Spring Data JPA, Hibernate
- **Database**: MySQL 8.0
- **Testing**: JUnit 5, Mockito
- **Build Tool**: Maven

---

## ⚙️ Prerequisites
Before you begin, ensure you have met the following requirements:
- **Java Development Kit (JDK) 23** installed.
- **Maven** installed (or use the provided Maven wrapper `mvnw`).
- **MySQL Server** installed and running.

---

## 🚀 Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/your-username/SpringERASM.git
cd SpringERASM
```

### 2. Configure the Database
Create a database in MySQL named `erasm_project`. Update your `src/main/resources/application.properties` or `application.yml` file with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/erasm_project
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build the Application
Use Maven to clean and build the project, skipping tests if necessary:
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

## 🧪 Testing

The project includes a comprehensive suite of unit tests covering core business logic across all major services (`AuthService`, `EmployeeService`, `ProjectService`, `ResourceRequestService`, `AllocationService`).

To run the tests:
```bash
./mvnw test
```

### 📊 HTML Test Report
We generate beautiful HTML test reports using the Maven Surefire Report Plugin.
To generate the report:
```bash
./mvnw test surefire-report:report
```
Once generated, you can view the report by opening this file in your browser:
`target/reports/surefire.html`

---

## 📁 Project Structure (Service Layer)
- `AuthService`: Handles secure user onboarding and JWT token generation.
- `EmployeeService`: Manages employee lifecycle and profile updates.
- `ProjectService`: Governs project creation and budget/timeline validation.
- `ResourceRequestService`: Enforces state-machine logic for requesting resources.
- `AllocationService`: Core business logic engine managing the 100% allocation cap and utilization metrics.

---

## 🤝 Contributing
Contributions, issues, and feature requests are welcome!

1. Fork the project.
2. Create your feature branch (`git checkout -b feature/AmazingFeature`).
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4. Push to the branch (`git push origin feature/AmazingFeature`).
5. Open a Pull Request.

---

## 📄 License
This project is licensed under the MIT License.
