# 🚀 TeamFlow – Full Stack Team & Project Management System

> A modern **Full Stack Team & Project Management System** built with **Spring Boot**, **Spring Security (JWT)**, **React**, and **MySQL** to help teams collaborate, manage projects, assign tasks, and track progress efficiently.

---

## 📖 Overview

**TeamFlow** is an enterprise-style project management application designed to streamline collaboration between team members. It provides secure authentication, project management, task assignment, dashboards, comments, activity tracking, and role-based access control.

The project follows **clean architecture** and **RESTful API** principles, making it scalable, maintainable, and production-ready.

---

# ✨ Features

## 🔐 Authentication & Security

- ✅ User Registration
- ✅ User Login
- ✅ JWT Authentication
- ✅ BCrypt Password Encryption
- ✅ Secure REST APIs
- ✅ Role-Based Authorization
- ✅ Project-Level Authorization
- ✅ Protected React Routes

---

## 📁 Project Management

- ✅ Create Project
- ✅ Update Project
- ✅ Delete Project
- ✅ View Project Details
- ✅ List User Projects
- ✅ Project Dashboard

---

## 👥 Team Management

- ✅ Add Team Members
- ✅ Remove Members
- ✅ Update Member Roles
- ✅ OWNER Permissions
- ✅ MANAGER Permissions
- ✅ MEMBER Permissions

---

## ✅ Task Management

- ✅ Create Task
- ✅ Update Task
- ✅ Delete Task
- ✅ Assign Task
- ✅ Update Status
- ✅ Set Priority
- ✅ Due Date Validation
- ✅ Task Details

---

## 🔍 Search & Filtering

- ✅ Pagination
- ✅ Sorting
- ✅ Keyword Search
- ✅ Status Filter
- ✅ Priority Filter
- ✅ Assignee Filter

---

## 💬 Collaboration

- ✅ Task Comments
- ✅ Edit Comments
- ✅ Delete Comments
- ✅ Activity History
- ✅ Assignment History
- ✅ Status Tracking

---

## 📊 Dashboard

### Personal Dashboard

- 📌 Total Projects
- 📌 Assigned Tasks
- 📌 TODO Tasks
- 📌 In Progress Tasks
- 📌 In Review Tasks
- 📌 Completed Tasks
- 📌 Overdue Tasks

### Project Dashboard

- 📌 Total Members
- 📌 Total Tasks
- 📌 Completed Tasks
- 📌 Pending Tasks
- 📌 Overdue Tasks
- 📌 Unassigned Tasks

---

## 👤 Personal Workspace

- ✅ My Tasks
- ✅ Due Soon Tasks
- ✅ Overdue Tasks

---

## ⚠ Exception Handling

- Global Exception Handler
- Validation Errors
- Authentication Errors
- Authorization Errors
- Resource Not Found
- Duplicate Resource Handling

---

## 📝 Logging

- Authentication Logs
- Request Logs
- Project Logs
- Task Logs
- Activity Logs

---

# 🛠 Tech Stack

## Backend

- ☕ Java
- 🌱 Spring Boot
- 🔐 Spring Security
- 🎟 JWT Authentication
- 🗄 Spring Data JPA
- 🏗 Hibernate
- 🐬 MySQL
- 📦 Maven
- ⚡ Lombok
- 📄 SLF4J Logging

---

## Frontend

- ⚛ React
- ⚡ Vite
- 🧭 React Router
- 🌐 Axios
- 🎨 Material UI
- 🧠 Context API

---

## Database

- 🐬 MySQL

---

# 🏗 Architecture

```
React Frontend
        │
        ▼
REST Controllers
        │
        ▼
Business Services
        │
        ▼
Repositories (JPA)
        │
        ▼
MySQL Database
```

---

# 📂 Backend Structure

```
src/main/java/com/dk

├── config
├── controller
├── dto
├── entity
├── enums
├── exception
├── logging
├── mapper
├── repository
├── security
├── service
├── validation
└── util
```

---

# 📂 Frontend Structure

```
src

├── api
├── assets
├── components
├── context
├── hooks
├── pages
├── routes
├── services
├── utils
├── App.jsx
└── main.jsx
```

---

# 🔑 User Roles

## Application Roles

- 👨‍💼 ADMIN
- 👤 USER

## Project Roles

- 👑 OWNER
- 🛠 MANAGER
- 👥 MEMBER

---

# 📡 REST API Modules

- 🔐 Authentication
- 📊 Dashboard
- 📁 Projects
- 👥 Project Members
- 📈 Project Dashboard
- ✅ Tasks
- 👤 My Tasks
- 💬 Comments
- 📜 Activity History

---

# 🎯 Implemented Features

- ✔ JWT Authentication
- ✔ Role-Based Access Control (RBAC)
- ✔ Project-Level Security
- ✔ CRUD Operations
- ✔ Pagination
- ✔ Sorting
- ✔ Filtering
- ✔ Searching
- ✔ DTO Pattern
- ✔ Mapper Pattern
- ✔ Validation
- ✔ Exception Handling
- ✔ Logging
- ✔ Activity Tracking
- ✔ Dashboard Analytics

---

# 🗄 Database Entities

- 👤 User
- 📁 Project
- 👥 ProjectMember
- ✅ Task
- 💬 TaskComment
- 📜 TaskActivity

---

# 🧩 Design Patterns

- Layered Architecture
- DTO Pattern
- Repository Pattern
- Service Pattern
- Builder Pattern
- Dependency Injection
- Mapper Pattern

---

# 📸 Screenshots

> *(Add screenshots after completing the React UI)*

- 🔐 Login Page
- 📊 Dashboard
- 📁 Projects
- 👥 Members
- ✅ Tasks
- 💬 Comments
- 📜 Activity Timeline
- 👤 My Tasks

---

# 🚀 Future Enhancements

- 👤 User Profile
- 📷 Profile Picture Upload
- 📎 Task Attachments
- 📧 Email Notifications
- 📱 SMS Notifications
- 🔔 Real-Time Notifications
- 💬 Team Chat
- 📅 Calendar & Meetings
- ☁ File Uploads
- 🔑 Password Reset
- 📧 Email Verification
- 🔐 Two-Factor Authentication
- 📊 Reports & Analytics
- 👨‍💼 Admin Dashboard
- 📝 Audit Logs
- 🐳 Docker Support
- ☁ AWS Deployment
- 🔄 CI/CD Pipeline
- ⚡ Redis Cache
- 🌐 WebSocket Integration

---

# 📚 What You'll Learn

This project demonstrates practical experience with:

- 🚀 Spring Boot Development
- 🔐 Spring Security
- 🎟 JWT Authentication
- 🗄 JPA & Hibernate
- 🌐 REST API Development
- ⚛ React Development
- 🎨 Material UI
- 🧠 State Management
- 🏗 Clean Architecture
- 📦 DTO & Mapper Pattern
- ⚠ Exception Handling
- 📝 Logging
- 🔍 Pagination & Filtering
- 👥 Role-Based Access Control

---

# 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to your branch
5. Open a Pull Request

---

# 👨‍💻 Author

**Deepak Kumar**
