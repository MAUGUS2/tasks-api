# 📋 Tasks API - Enterprise Task Management System

[![Java](https://img.shields.io/badge/Java-17+-orange?style=flat&logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-green?style=flat&logo=spring)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue?style=flat&logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-red?style=flat&logo=apache-maven)](https://maven.apache.org/)

> **Professional RESTful API** for comprehensive task management with full CRUD operations, built with industry-standard technologies and best practices.

## 🎯 Project Overview

A robust, production-ready REST API designed for efficient task management operations. This project demonstrates enterprise-level Spring Boot development, implementing clean architecture principles, comprehensive error handling, and professional API design patterns.

**Academic Context:**  
📚 **Course:** Web Development - Back End  
👨‍🎓 **Student:** Matheus Augusto  
🆔 **ID:** 4822103  
📅 **Year:** 2025  

---

## ✨ Key Features

- 🔄 **Complete CRUD Operations** - Create, Read, Update, Delete
- 🏗️ **Clean Architecture** - MVC pattern with proper separation of concerns  
- 🗄️ **JPA/Hibernate Integration** - Automatic database schema management
- ✅ **Input Validation** - Jakarta Bean Validation with custom constraints
- 📊 **Professional REST API** - Following REST principles and HTTP standards
- 🔒 **Database Connection Pooling** - HikariCP for optimal performance
- 📝 **Comprehensive Documentation** - Javadoc and API documentation
- 🧪 **Testing Ready** - Unit tests with Spring Boot Test framework

---

## 🚀 Technology Stack

| Category | Technology | Version | Purpose |
|----------|------------|---------|---------|
| **Language** | Java | 17+ | Core development language |
| **Framework** | Spring Boot | 3.5.5 | Main application framework |
| **Database** | MySQL | 8.0+ | Primary data storage |
| **ORM** | Hibernate | 6.6.26 | Object-relational mapping |
| **Build Tool** | Maven | 3.9+ | Dependency management & build |
| **Validation** | Jakarta Validation | 3.x | Input data validation |
| **Connection Pool** | HikariCP | Built-in | Database connection pooling |

---

## 📊 API Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Client        │───▶│  TaskController │───▶│  TaskRepository │
│  (Postman/cURL) │    │   @RestController│    │   @Repository   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │                        │
                                ▼                        ▼
                       ┌─────────────────┐    ┌─────────────────┐
                       │  Validation     │    │   Task Entity   │
                       │  @NotBlank      │    │   @Entity       │
                       └─────────────────┘    └─────────────────┘
                                                        │
                                                        ▼
                                               ┌─────────────────┐
                                               │  MySQL Database │
                                               │   (tasksdb)     │
                                               └─────────────────┘
```

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/maugus/tasks/api/
│   │   ├── 🎯 Application.java              # Main Spring Boot application
│   │   ├── 📋 controller/
│   │   │   └── TaskController.java          # REST endpoints handler
│   │   ├── 🗃️ model/
│   │   │   └── Task.java                    # JPA entity model
│   │   └── 🔄 repository/
│   │       └── TaskRepository.java          # Data access layer
│   └── 📄 resources/
│       ├── application.properties           # Application configuration
│       ├── static/                         # Static web assets (optional)
│       └── templates/                      # View templates (optional)
└── test/
    └── java/com/maugus/tasks/api/
        └── ApplicationTests.java            # Integration tests
```

---

## 🗄️ Data Model

### Task Entity Schema

| Field | Type | Constraints | Description |
|-------|------|-------------|-------------|
| `id` | `Long` | `@Id` `@GeneratedValue` | Primary key (auto-increment) |
| `nome` | `String` | `@NotBlank` | Task name (required) |
| `dataEntrega` | `LocalDate` | - | Due date (optional) |
| `responsavel` | `String` | `@NotBlank` | Responsible person (required) |

### Generated MySQL Table
```sql
CREATE TABLE task (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_entrega DATE,
    responsavel VARCHAR(255) NOT NULL
) ENGINE=InnoDB;
```

---

## 🌐 REST API Endpoints

### 📋 Task Management Operations

| HTTP Method | Endpoint | Description | Request Body | Response |
|-------------|----------|-------------|--------------|----------|
| `POST` | `/tasks` | Create new task | Task JSON | `201` + Created task |
| `GET` | `/tasks` | List all tasks | None | `200` + Tasks array |
| `GET` | `/tasks/{id}` | Get task by ID | None | `200` + Task OR `404` |
| `PUT` | `/tasks/{id}` | Update existing task | Task JSON | `200` + Updated task OR `404` |
| `DELETE` | `/tasks/{id}` | Delete task | None | `204` OR `404` |

### 📝 Request/Response Examples

#### Create Task
```http
POST /tasks HTTP/1.1
Content-Type: application/json

{
  "nome": "Implement user authentication",
  "dataEntrega": "2025-12-31",
  "responsavel": "Matheus Augusto"
}
```

#### Response
```http
HTTP/1.1 201 Created
Content-Type: application/json

{
  "id": 1,
  "nome": "Implement user authentication",
  "dataEntrega": "2025-12-31",
  "responsavel": "Matheus Augusto"
}
```

---

## ⚙️ Installation & Setup

### 📋 Prerequisites

- ☕ **Java 17+** - [Download OpenJDK](https://openjdk.org/)
- 📦 **Maven 3.9+** - [Installation Guide](https://maven.apache.org/install.html)
- 🗄️ **MySQL 8.0+** - [MySQL Installation](https://dev.mysql.com/downloads/installer/)

### 🗃️ Database Configuration

1. **Create Database Schema:**
```sql
CREATE DATABASE tasksdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. **Create Application User:**
```sql
CREATE USER 'tasksuser'@'localhost' IDENTIFIED BY 'taskspass';
GRANT ALL PRIVILEGES ON tasksdb.* TO 'tasksuser'@'localhost';
FLUSH PRIVILEGES;
```

3. **Verify Connection:**
```bash
mysql -u tasksuser -ptaskspass -e "USE tasksdb; SHOW TABLES;"
```

### 🚀 Application Startup

1. **Clone Repository:**
```bash
git clone https://github.com/YOUR_USERNAME/tasks-api.git
cd tasks-api
```

   > Replace `YOUR_USERNAME` with your actual GitHub username

2. **Build Project:**
```bash
mvn clean compile
```

3. **Run Tests:**
```bash
mvn test
```

4. **Start Application:**
```bash
mvn spring-boot:run
```

5. **Verify Startup:**
```bash
curl http://localhost:8080/tasks
# Expected: [] (empty array)
```

---

## 🧪 API Testing Guide

### Using cURL

#### 🔨 Create Task
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Complete API documentation",
    "dataEntrega": "2025-10-15",
    "responsavel": "Development Team"
  }'
```

#### 📋 List All Tasks
```bash
curl -X GET http://localhost:8080/tasks
```

#### 🔍 Get Specific Task
```bash
curl -X GET http://localhost:8080/tasks/1
```

#### ✏️ Update Task
```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Complete API documentation - UPDATED",
    "dataEntrega": "2025-10-20",
    "responsavel": "Senior Developer"
  }'
```

#### 🗑️ Delete Task
```bash
curl -X DELETE http://localhost:8080/tasks/1
```

### Using Postman

1. Import the API collection
2. Set base URL: `http://localhost:8080`
3. Configure headers: `Content-Type: application/json`
4. Test all CRUD operations

---

## 🔧 Configuration Details

### application.properties
```properties
# Application Identity
spring.application.name=tasks.api
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/tasksdb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=tasksuser
spring.datasource.password=taskspass
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 🎛️ Profile-based Configuration
- **Development:** Detailed logging, SQL output enabled
- **Production:** Optimized for performance, minimal logging

---

## 📊 HTTP Status Codes

| Code | Status | Usage |
|------|--------|-------|
| `200` | OK | Successful GET, PUT operations |
| `201` | Created | Successful POST operation |
| `204` | No Content | Successful DELETE operation |
| `400` | Bad Request | Invalid request data |
| `404` | Not Found | Resource not found |
| `500` | Internal Server Error | Server-side error |

---

## 🛠️ Development Commands

### Maven Lifecycle
```bash
# Clean build artifacts
mvn clean

# Compile source code
mvn compile

# Run unit tests
mvn test

# Package application
mvn package

# Run application
mvn spring-boot:run

# Generate documentation
mvn javadoc:javadoc
```

### Production Deployment
```bash
# Create production JAR
mvn clean package

# Run production application
java -jar target/tasks.api-0.0.1-SNAPSHOT.jar

# With custom port and profile
java -jar target/tasks.api-0.0.1-SNAPSHOT.jar --server.port=8081 --spring.profiles.active=prod
```

---

## 🏗️ Architecture Decisions

### Design Patterns Used
- **Repository Pattern** - Data access abstraction
- **MVC Architecture** - Separation of concerns
- **Dependency Injection** - Loose coupling
- **RESTful Design** - Standardized API interface

### Best Practices Implemented
- ✅ Input validation with Jakarta Bean Validation
- ✅ Proper HTTP status code usage
- ✅ Comprehensive error handling
- ✅ Clean code principles
- ✅ Professional documentation
- ✅ Separation of concerns
- ✅ SOLID principles adherence

---

## 🧪 Testing Strategy

### Unit Tests
- Service layer testing
- Repository integration testing
- Controller endpoint testing

### Integration Tests
- Full application context testing
- Database integration verification
- API endpoint validation

### Manual Testing
- Postman collection for API testing
- cURL commands for quick verification
- Database state validation

---

## 📈 Performance Considerations

- **Connection Pooling:** HikariCP for optimal database performance
- **JPA Optimization:** Lazy loading and query optimization
- **Caching Strategy:** Built-in Spring Boot caching capabilities
- **Resource Management:** Proper connection and transaction handling

---

## ⚡ Quick Start (TL;DR)

For experienced developers who want to get started immediately:

```bash
# Prerequisites: Java 17+, Maven 3.9+, MySQL 8.0+
git clone https://github.com/YOUR_USERNAME/tasks-api.git
cd tasks-api

# Database setup
mysql -u root -p -e "CREATE DATABASE tasksdb; CREATE USER 'tasksuser'@'localhost' IDENTIFIED BY 'taskspass'; GRANT ALL PRIVILEGES ON tasksdb.* TO 'tasksuser'@'localhost'; FLUSH PRIVILEGES;"

# Run application
mvn spring-boot:run

# Test API
curl http://localhost:8080/tasks
curl -X POST http://localhost:8080/tasks -H "Content-Type: application/json" -d '{"nome":"Test Task","responsavel":"Developer"}'
```

---

## 🔧 Troubleshooting

### Common Issues and Solutions

#### 🚫 **Port 8080 already in use**
```bash
# Find process using port 8080
lsof -i :8080

# Kill the process (replace PID)
kill -9 <PID>

# Or use different port
mvn spring-boot:run -Dserver.port=8081
```

#### 🗄️ **Database connection issues**
```bash
# Test MySQL connection
mysql -u tasksuser -ptaskspass -e "USE tasksdb; SHOW TABLES;"

# Check MySQL service status (macOS)
brew services list | grep mysql

# Start MySQL service
brew services start mysql
```

#### 🔨 **Maven compilation errors**
```bash
# Clean and refresh dependencies
mvn clean install -U

# Skip tests if needed
mvn clean compile -DskipTests
```

#### ☕ **Java version issues**
```bash
# Check Java version
java -version

# Set JAVA_HOME if needed
export JAVA_HOME=/path/to/java17
```

---

## 🔒 Security Notes

- Input validation prevents SQL injection
- Proper error handling prevents information leakage
- Database credentials should be externalized in production
- Consider implementing authentication for production use

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [REST API Best Practices](https://restfulapi.net/)

---

## 🤝 Contributing

This is an academic project, but contributions for educational purposes are welcome:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit changes (`git commit -am 'Add new feature'`)
4. Push to branch (`git push origin feature/new-feature`)
5. Create Pull Request

---

## 📄 License

This project is developed for educational purposes as part of the Web Development - Back End course.

---

## 👨‍💻 Author

**Matheus Augusto**  
🎓 Software Engineering Student  
📧 Academic Project - Web Development Back End  
📅 2025

---

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- MySQL community for the robust database system
- Academic community for continuous learning support
- Open source contributors for inspiration and guidance

---

<div align="center">

**⭐ If this project helped you learn Spring Boot, please consider giving it a star! ⭐**

Made with ❤️ for learning purposes

</div>