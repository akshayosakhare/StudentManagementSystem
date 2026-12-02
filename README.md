# [Project Name, e.g., Enterprise Inventory System (J2EE MVC)]

A full-stack web application built using pure J2EE (Servlets, JSP, JDBC) following the strict MVC (Model-View-Controller) design pattern. 

> **Why I built this:** I built this project using raw J2EE to show my understanding of how web containers, request dispatching, session management, and manual JDBC connections work under the hood.

---

## 🛠 Tech Stack
* **Backend:** Java 21, Jakarta/Java EE (Servlets, JSP, JSTL)
* **Database:** MySQL 8.0 , JDBC
* **Server:** Apache Tomcat Version 9.0.121
* **Build Tool:** Standard Dynamic Web Project

---

## 🏗 Architecture & Request Flow
This application separates concerns strictly into layers:
1. **View (JSP/HTML/CSS):** Renders dynamic data using JSTL and Expression Language (EL) without scriptlets.
2. **Controller (Servlets):** Intercepts HTTP requests (`GET`/`POST`), validates input, and delegates work.
3. **Service Layer:** Handles core business logic and transaction boundaries.
4. **DAO Layer (JDBC):** Executes parameterized SQL queries (`PreparedStatement`) to prevent SQL injection.

---

## ✨ Key Features
- [x] User Authentication & Session Management (`HttpSession` & Filters)
- [ ] Full CRUD operations for [Main Entity]
- [ ] Server-side input validation and custom error handling (`web.xml`)
- *(Check these off as you build them!)*

---

## 🚀 Local Setup Instructions

### Prerequisites
* JDK [21]
* Apache Tomcat [9.0.121]
* [MySQL]

### 1. Database Setup
Run the included SQL script to create the database and tables:
```sql
source database/schema.sql;
```
Update your database credentials in `src/main/resources/db.properties` (or `DBConnection.java`).

### 2. Build & Deploy
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Import the project into Eclipse/IntelliJ as a Maven/Dynamic Web Project.
3. Run the project on your configured Apache Tomcat server.
4. Access the app at `http://localhost:8080/YOUR_APP_CONTEXT`.

---

## 📸 Screenshots


---

## 💡 Key Takeaways (J2EE vs. Spring Boot)
* **Manual Wiring vs. IoC:** Managing DAO and Service instances manually in Servlets highlighted why Spring's Dependency Injection is essential for large apps.
* **Front Controller Pattern:** Mapping multiple URLs to specific Servlets showed me the exact problem Spring's `DispatcherServlet` solves.
