# Helpdesk Ticket Management System

A full-stack web application developed using **React.js, Java, Spring Boot, Spring Security, JWT Authentication, and PostgreSQL**. This application allows users to create and track support tickets, while support staff and administrators can manage tickets by updating their status and priority.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [User Roles and Permissions](#user-roles-and-permissions)
- [Ticket Management](#ticket-management)
- [Project Architecture](#project-architecture)
- [Database Design](#database-design)
- [Project Structure](#project-structure)
- [Authentication and Security](#authentication-and-security)
- [API Endpoints](#api-endpoints)
- [Installation and Setup](#installation-and-setup)
- [Database Migration](#database-migration)
- [Postman API Testing](#postman-api-testing)
- [Deployment](#deployment)
- [Future Improvements](#future-improvements)

---

## Project Overview

The Helpdesk Ticket Management System is designed to simplify the process of reporting and managing technical support issues.

Users can register, log in, create support tickets, and track their progress through a dashboard.

The application supports three roles:

- **USER:** Creates and manages personal support tickets.
- **SUPPORT:** Views all tickets and updates ticket status and priority.
- **ADMIN:** Has staff-level ticket management permissions.

The project follows a layered backend architecture using Spring Boot and Spring Data JPA, with PostgreSQL as its current database.

## Features

### Authentication and User Management
- User registration and login.
- JWT-based authentication.
- Secure password hashing using BCrypt.
- Role-based access control.
- Protected dashboard.
- Logout functionality.
- Email availability checking.
- Password reset functionality.

### Ticket Management
- Create new support tickets.
- View tickets.
- Edit and delete eligible tickets.
- Update ticket status and priority for staff.
- Search tickets.
- View ticket statistics.
- Track ticket progress.

### Dashboard
- User-friendly dashboard.
- Ticket statistics.
- Recent tickets.
- Search functionality.
- Role-based dashboard access.
- User profile information.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | React.js |
| Styling | CSS |
| Backend | Java |
| Backend Framework | Spring Boot |
| Java Version | Java 17 |
| ORM | Spring Data JPA / Hibernate |
| Database | PostgreSQL |
| Previous Database | MySQL |
| Database Management | DBeaver |
| Security | Spring Security |
| Authentication | JWT |
| Password Hashing | BCrypt |
| API Testing | Postman |
| Build Tool | Maven |
| Version Control | Git |
| Code Hosting | GitHub |
| Frontend Deployment | Render |
| Backend Deployment | Render |
| Backend Packaging | Docker |

## User Roles and Permissions

The application implements role-based authorization.

| Feature | USER | SUPPORT | ADMIN |
|---|:---:|:---:|:---:|
| Register and Login | Yes | Yes | Yes |
| Create Ticket | Yes | No | No |
| View Own Tickets | Yes | Yes | Yes |
| View All Tickets | No | Yes | Yes |
| Edit Own OPEN Tickets | Yes | No | No |
| Delete Own OPEN Tickets | Yes | No | No |
| Update Ticket Status | No | Yes | Yes |
| Update Ticket Priority | No | Yes | Yes |

Public registration assigns the USER role. SUPPORT and ADMIN roles are intended to be assigned through authorized administrative processes.

## Ticket Management

### Ticket Priorities

- LOW
- MEDIUM
- HIGH

### Ticket Statuses

- OPEN
- IN_PROGRESS
- RESOLVED
- CLOSED

### Ticket Workflow

A typical ticket progresses through the following stages:

1. A user creates a ticket.
2. The ticket is initially assigned OPEN status.
3. Support staff reviews the ticket.
4. Staff updates its status and priority.
5. The ticket progresses through resolution.
6. The ticket is marked CLOSED when completed.

## Project Architecture

The application follows a layered architecture.

**Frontend: React.js**

Handles the user interface, dashboard, forms, navigation, and API communication.

**Backend: Spring Boot**

Handles business logic, request processing, validation, authentication, and authorization.

**Controller Layer**

Receives HTTP requests and sends responses.

**Service Layer**

Contains business logic, validation, and role-based permission checks.

**Repository Layer**

Uses Spring Data JPA to communicate with the database.

**Entity Layer**

Defines Java entities mapped to database tables.

### Application Flow

```text
React Frontend
      |
      | HTTP Requests (Axios)
      |
      v
Spring Boot Backend
      |
      v
Spring Security + JWT
      |
      v
Controller Layer
      |
      v
Service Layer
      |
      v
Repository Layer
      |
      v
PostgreSQL Database
```

## Database Design

The current application uses **PostgreSQL**, hosted on Render.

The project originally used MySQL during development. Existing MySQL user and ticket records were migrated to PostgreSQL using DBeaver.

### Main Database Tables

#### 1. users

Stores user account information.

| Column | Description |
|---|---|
| id | Unique user ID |
| name | User name |
| email | User email |
| password | BCrypt-hashed password |
| role | USER, SUPPORT, or ADMIN |
| created_at | Account creation timestamp |
| has_logged_in | Tracks first successful login |

#### 2. tickets

Stores support ticket information.

| Column | Description |
|---|---|
| id | Unique ticket ID |
| user_id | ID of the ticket owner |
| title | Ticket title |
| description | Ticket description |
| priority | LOW, MEDIUM, HIGH |
| status | OPEN, IN_PROGRESS, RESOLVED, CLOSED |
| created_at | Ticket creation timestamp |
| updated_at | Last update timestamp |

### Database Relationship

One user can create multiple tickets.

```text
       USERS
         |
         | 1
         |
         | Many
         |
       TICKETS
```

The `user_id` column in the tickets table acts as a foreign key referencing `users.id`.

## Project Structure

```text
Helpdesk Ticket Management System/
│
├── Back-end/
│   └── demo/
│       └── demo/
│           ├── src/
│           │   └── main/
│           │       ├── java/
│           │       │   └── com/helpdesk/backend/
│           │       │       ├── config/
│           │       │       ├── controller/
│           │       │       ├── dto/
│           │       │       ├── entity/
│           │       │       ├── repository/
│           │       │       ├── security/
│           │       │       ├── service/
│           │       │       └── BackendApplication.java
│           │       │
│           │       └── resources/
│           │           └── application.properties
│           │
│           ├── Dockerfile
│           └── pom.xml
│
├── Front-end/
│   └── Ticket/
│       ├── public/
│       ├── src/
│       │   ├── components/
│       │   ├── pages/
│       │   ├── services/
│       │   ├── Api/
│       │   ├── App.jsx
│       │   └── App.css
│       │
│       ├── package.json
│       └── vite.config.js
│
├── .gitignore
└── README.md
```

## Authentication and Security

The application uses Spring Security and JWT for authentication and authorization.

### Registration Flow

1. User enters registration details.
2. React sends the registration request to Spring Boot.
3. Backend checks whether the email already exists.
4. Password is hashed using BCrypt.
5. User information is saved in PostgreSQL.
6. The user receives a registration response.

### Login Flow

1. User enters email and password.
2. Backend verifies the credentials.
3. Spring Security validates the password.
4. JWT is generated after successful authentication.
5. Backend returns the token and user information.
6. React stores authentication information in localStorage.
7. The user can access protected application features.

### JWT Authentication

For protected API requests, the frontend sends the JWT in the Authorization header.

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

The `JwtAuthenticationFilter` validates the token and establishes the authenticated user context.

### Security Classes

- `SecurityConfig.java`
- `JwtAuthenticationFilter.java`
- `JwtService.java`
- `CustomUserDetailsService.java`

## API Endpoints

Base URL for local backend:

```text
http://localhost:8080
```

### User APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/users/register` | Register a user |
| POST | `/api/users/login` | User login |
| POST | `/api/users/check-email` | Check email availability |
| POST | `/api/users/reset-password` | Password reset |

### Ticket APIs

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/tickets` | Fetch tickets |
| POST | `/api/tickets` | Create a ticket |
| PUT | `/api/tickets/{id}` | Update a ticket |
| PATCH | `/api/tickets/{id}/staff` | Staff updates status and priority |
| DELETE | `/api/tickets/{id}` | Delete a ticket |

**Note:** API access depends on authentication, user role, ticket ownership, and ticket status. Check the controller mappings for the exact HTTP methods and request formats in your current source code.

## Installation and Setup

### Prerequisites

Install the following:

- Java Development Kit (JDK) 17 or later.
- Node.js and npm.
- Maven.
- PostgreSQL database access.
- Git.
- Postman.
- DBeaver (optional, for database management).

### 1. Clone the Repository

```bash
git clone https://github.com/Aditya2716/Helpdesk-Ticket-Management-System.git
```

Navigate into the project:

```bash
cd Helpdesk-Ticket-Management-System
```

### 2. Backend Setup

Navigate to the backend directory:

```bash
cd Back-end/demo/demo
```

Configure the database connection and JWT secret in your local environment.

The backend configuration uses these environment variables:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
APP_JWT_SECRET
PORT
```

For PostgreSQL, the database URL follows this format:

```text
jdbc:postgresql://HOST:5432/DATABASE_NAME
```

Do not commit real database credentials or JWT secrets to GitHub.

Run the backend:

```bash
mvn spring-boot:run
```

Backend runs locally on:

```text
http://localhost:8080
```

### 3. Frontend Setup

Open another terminal and navigate to:

```bash
cd Front-end/Ticket
```

Install dependencies:

```bash
npm install
```

Start the frontend:

```bash
npm run dev
```

The Vite development server runs on:

```text
http://localhost:5174
```

Make sure the Axios base URL in `src/Api/axiosConfig.js` points to the backend you want to use.

## Database Migration

The project initially used MySQL and was later migrated to PostgreSQL.

The migration was performed using DBeaver.

### Migration Steps

1. Connect the MySQL database in DBeaver.
2. Connect the Render PostgreSQL database in DBeaver.
3. Select the required MySQL tables.
4. Use DBeaver's data transfer functionality.
5. Select PostgreSQL as the destination.
6. Transfer the `users` and `tickets` tables.
7. Verify the table structures and migrated records.
8. Verify primary keys, foreign keys, and relationships.
9. Test the application using PostgreSQL.

The migrated data allows the application to continue using the existing user and ticket records without starting with an empty database.

## Postman API Testing

Postman is used to test backend REST APIs.

Important testing scenarios include:

1. Register a new USER.
2. Log in and receive a JWT token.
3. Create a ticket using the USER token.
4. Fetch the user's tickets.
5. Verify that a user cannot access another user's restricted ticket.
6. Verify that SUPPORT and ADMIN can view all tickets.
7. Verify that staff can update ticket status and priority.
8. Verify that unauthorized users cannot access protected APIs.
9. Verify that users can delete their own eligible OPEN tickets.

### Common HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 500 | Internal Server Error |

## Deployment

The project is deployed using Render.

### Deployment Components

| Component | Platform |
|---|---|
| Frontend | Render |
| Backend | Render |
| Database | Render PostgreSQL |
| Backend Containerization | Docker |
| Source Code | GitHub |

### Deployment Links

**Frontend Application:**

https://helpdesk-ticket-management-system-zobf.onrender.com

**Backend API:**

https://helpdesk-backend-api-7bcm.onrender.com

**GitHub Repository:**

https://github.com/Aditya2716/Helpdesk-Ticket-Management-System

### Backend Deployment

The backend is packaged using Docker and deployed on Render.

The Dockerfile uses Maven with Java 17 to build the application and a Java 17 runtime image to execute it.

### Database Deployment

PostgreSQL is hosted on Render.

The backend connects to PostgreSQL using environment variables configured in the Render service.

### Frontend Deployment

The React frontend is built using Vite and hosted on Render.

The frontend communicates with the deployed backend using Axios.

## Future Improvements

Possible enhancements for future versions include:

- Email notifications when ticket status changes.
- Forgot-password verification using OTP.
- Ticket assignment to individual support agents.
- Ticket comments and communication history.
- File attachments for support tickets.
- Pagination and advanced filtering.
- Audit logs for administrative actions.
- Automated unit and integration testing.

---

## Author

**Developed as a Full-Stack Web Development Project.**

### Project Summary

The Helpdesk Ticket Management System demonstrates full-stack development using React.js and Spring Boot, secure JWT-based authentication, role-based authorization, REST API development, relational database management using PostgreSQL, and application deployment using Render and Docker.

**Technologies:** React.js | Java | Spring Boot | Spring Security | JWT | PostgreSQL | Hibernate | Maven | Docker | Render | Postman | GitHub
