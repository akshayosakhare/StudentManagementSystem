# Student Management System (J2EE MVC)

A full-stack web application built using pure Java EE (Servlets, JSP, JDBC) following the strict MVC (Model-View-Controller) design pattern.

**Why I built this:** I built this project using raw Java EE to demonstrate my understanding of how web containers, request dispatching, session management, and manual JDBC connections work under the hood before abstracting them away with Spring Boot.

---

## 🛠 Tech Stack
* **Backend:** Java 21, Java EE (Servlets, JSP, JSTL 1.2)
* **Database:** MySQL 8.0, JDBC
* **Server:** Apache Tomcat 9.0.121
* **Build Tool:** Eclipse Dynamic Web Project (Standard `WEB-INF/lib` dependency management)

---

## 🏗 Architecture & Request Flow
This application separates concerns strictly into layers:

1. **View (JSP/HTML/CSS):** Renders dynamic data using JSTL and Expression Language (EL) without Java scriptlets.
2. **Controller (Servlets):** Intercepts HTTP requests (`GET`/`POST`), validates input, and delegates work.
3. **Service Layer:** Handles core business logic and transaction boundaries.
4. **DAO Layer (JDBC):** Executes parameterized SQL queries (`PreparedStatement`) to prevent SQL injection.

---

## ✨ Key Features
- [x] User Authentication & Role-Based Access Control (`HttpSession` & `Filter`)
- [ ] Full CRUD operations for Students
- [ ] Server-side input validation and custom error handling (`web.xml`)

---

## 🚀 Local Setup Instructions

### Prerequisites
* JDK 21
* Apache Tomcat 9.0.121
* MySQL 8.0+

### 1. Database Setup
Run the included SQL script to create the database and tables:
```sql
source database/schema.sql;
```
Update your database credentials in `src/main/resources/db.properties` *(or `DBConnection.java`)*.

### 2. Build & Deploy
1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Open Eclipse and import the project via **File -> Import -> Existing Projects into Workspace**.
3. Ensure `mysql-connector-j` and `jstl-1.2.jar` are present in `src/main/webapp/WEB-INF/lib`.
4. Run the project on your configured **Apache Tomcat 9** server.
5. Access the app at `http://localhost:8080/StudentManagementSystem`.

---

## 📸 Screenshots
*(Screenshots of Login, Dashboard, and Student CRUD views will be added upon UI completion)*

---

## 💡 Key Takeaways (Java EE vs. Spring Boot)
* **Manual Wiring vs. IoC:** Managing DAO and Service instances manually inside Servlets highlighted why Spring's Dependency Injection is essential for large applications.
* **Front Controller Pattern:** Mapping multiple URLs to individual Servlets demonstrated the exact routing problem Spring's `DispatcherServlet` solves.
