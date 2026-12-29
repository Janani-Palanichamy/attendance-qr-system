# QR-Based Smart Attendance Management System

## 📌 Project Overview

The **QR-Based Smart Attendance Management System** is a smart attendance tracking application developed using Java and Spring Boot. It aims to simplify the traditional attendance process by allowing students to mark their attendance using QR codes.

The system incorporates QR code generation, location-based validation and session expiry to make attendance marking more efficient and reliable.

Teachers can create attendance sessions, generate QR codes associated with their locations, and allow students to mark attendance within a predefined geographical radius.

## 🎯 Key Features

- **User Registration:** Supports registration of students and teachers.
- **User Login:** Provides email and password-based login functionality.
- **QR Code Generation:** Generates unique QR codes for attendance sessions.
- **Session Management:** Teachers can create attendance sessions.
- **Time-Based Validation:** QR attendance sessions automatically expire after 2 minutes.
- **Location-Based Verification:** Students must be within a 50-metre radius of the teacher's location to mark attendance.
- **Duplicate Prevention:** Prevents students from marking attendance more than once in the same session.
- **Attendance Tracking:** Stores student attendance details along with timestamps.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.2.5 | Backend framework |
| Spring Data JPA | Database operations |
| MySQL | Database |
| ZXing 3.5.3 | QR code generation |
| Maven | Dependency management |
| Lombok | Reducing boilerplate code |
| REST API | Client-server communication |

## 🏗️ Project Architecture

The project follows a layered architecture:

```text
attendance-qr-system/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/attendancedesignathon/
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   ├── AttendanceController.java
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── QRCodeController.java
│   │   │   │   └── SessionController.java
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── Attendance.java
│   │   │   │   ├── Session.java
│   │   │   │   └── User.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── AttendanceRepository.java
│   │   │   │   ├── SessionRepository.java
│   │   │   │   └── UserRepository.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   ├── AttendanceService.java
│   │   │   │   ├── AuthService.java
│   │   │   │   └── SessionService.java
│   │   │   │
│   │   │   ├── util/
│   │   │   │   ├── LocationUtil.java
│   │   │   │   └── QRCodeGenerator.java
│   │   │   │
│   │   │   └── AttendanceDesignathonApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## ⚙️ System Workflow

1. A teacher registers or logs into the system.
2. The teacher creates an attendance session by providing their geographical coordinates.
3. The system creates a session with a 2-minute expiry time.
4. A QR code is generated containing the session ID and teacher's location.
5. Students scan the generated QR code.
6. The student's location is checked against the teacher's session location.
7. The system validates the session expiry and checks for duplicate attendance.
8. If all validations are successful, attendance is recorded in the MySQL database.

## 🔗 REST API Endpoints

### 1. Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login using email and password |

### 2. Session Management API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/session/create` | Create a new attendance session |

**Parameters:**
- `teacherId`
- `lat`
- `lon`

### 3. QR Code API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/qr/{sessionId}` | Generate QR code for a session |

The endpoint returns a QR code in PNG image format.

### 4. Attendance API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/attendance/mark` | Mark student attendance |

**Parameters:**
- `studentId`
- `sessionId`
- `lat`
- `lon`

## 🗄️ Database Design

The application uses MySQL with three main entities:

**1. User**
- User ID
- Name
- Email
- Password
- Role (STUDENT / TEACHER)

**2. Session**
- Session ID
- Teacher ID
- Latitude
- Longitude
- Expiry Time

**3. Attendance**
- Attendance ID
- Student ID
- Session ID
- Timestamp

Spring Data JPA is used for database interaction and Hibernate automatically manages the entity tables.

## 🚀 Installation and Setup

### Prerequisites

Make sure you have installed:

- Java JDK 17 or above
- Maven
- MySQL Server
- IntelliJ IDEA / Eclipse / VS Code

### Step 1: Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### Step 2: Navigate to the Project

```bash
cd attendance-qr-system
```

### Step 3: Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE attendance_db;
```

### Step 4: Configure Database Connection

Update `src/main/resources/application.properties`:

```properties
spring.application.name=attendance-designathon

spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Step 5: Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Alternatively, run the `AttendanceDesignathonApplication.java` file from your IDE.

The backend application will start at:

```text
http://localhost:8080
```

## 🧪 Testing

The REST APIs can be tested using:

- Postman
- Thunder Client
- cURL

Test the registration, login, session creation, QR generation and attendance marking endpoints.

## 🔮 Future Enhancements

- Develop a responsive frontend for students and teachers.
- Implement secure password hashing and token-based authentication.
- Add attendance reports and analytics.
- Provide teacher and student dashboards.
- Integrate a dedicated QR scanning interface.
- Add attendance history and export functionality.
- Improve location verification and security.

## 👩‍💻 Contributors

Developed as a QR-Based Smart Attendance Management System project.

## 📄 License

This project is developed for educational and academic purposes.
