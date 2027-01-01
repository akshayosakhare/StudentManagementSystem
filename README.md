# Student Management System (Java Servlet/JSP MVC)

A server-rendered Java web application built as a hands-on MVC capstone **without Spring or Maven**. It uses Servlets, JSP/JSTL, JDBC, MySQL, and Apache Tomcat 9 to demonstrate how HTTP requests, sessions, filters, listeners, validation, and persistence work together.

**Why I built this:** To show my understanding of the mechanics of Java web applications which builds into my knowledge of Spring MVC and Spring Boot. The project was developed incrementally, with independent component tests and browser-based regression testing.

## Technology stack

- Java 21 (development runtime); `javax.servlet` / Servlet 4.0
- JSP, Expression Language (EL), JSTL 1.2
- JDBC with MySQL 8.x
- Apache Tomcat 9 (developed/tested with 9.0.121)
- Eclipse **Dynamic Web Project**; manual library management (not Maven)
- HTML and basic CSS

## Features

- Authentication with PBKDF2-HMAC-SHA256 salted password hashes
- ADMIN and TEACHER roles: ADMIN manages students; TEACHER views and searches
- Add, list, edit, delete, and search students (name or roll number)
- Server-side validation, form-value preservation, and duplicate roll-number handling
- PreparedStatement-based DAO operations and explicit database exception translation
- Session management, session ID rotation on login, POST logout, and session listeners
- Authentication, authorization, CSRF, and UTF-8 encoding filters
- CSRF tokens on modifying forms; POST-only deletion
- Temporary in-memory login-attempt throttling
- Custom error pages for HTTP 400, 403, 404, and 500; duplicate input conflict uses HTTP 409
- Escaped JSP output and literal SQL LIKE search handling

## Architecture

```text
Browser -> Filters -> Servlet Controllers -> Services -> DAOs -> MySQL
                                   |                   
                                   -> request attributes -> JSP views (WEB-INF)
```

- **Model:** `Student`, `Users`
- **Controller:** Servlets for login/logout, dashboard, student list/search, add/edit/delete
- **Service:** `StudentService`, `AuthService` coordinate application rules
- **DAO:** `StudentDAO` / `UserDAO` and JDBC implementations
- **Validation:** `StudentValidator`, `ValidationResult`, validation exceptions
- **Security:** `PasswordUtil`, `CsrfTokenUtil`, `LoginAttemptTracker`, filters
- **Listeners:** application, session tracking, and authenticated-session tracking
- **Views:** JSP pages under `WEB-INF/views` with JSTL and EL
- **Configuration:** `WEB-INF/web.xml` for filters, sessions, and error mappings

## Roles

| Operation | ADMIN | TEACHER |
|---|---|---|
| View/search students | Yes | Yes |
| Add/edit/delete students | Yes | No |

Authorization is enforced on the server, not merely by hiding UI controls.

## Local setup (Eclipse Dynamic Web Project)

### Prerequisites

1. JDK 21 and Eclipse with Enterprise Java/Web tooling.
2. Apache Tomcat **9**, configured as an Eclipse runtime.
3. MySQL 8.x and MySQL Workbench or another SQL client.
4. Required third-party JARs (download separately; **JAR files are not committed**):
   - **MySQL Connector/J** (8.x-compatible driver containing `com.mysql.cj.jdbc.Driver`). [Official download](https://dev.mysql.com/downloads/connector/j/)
   - **JSTL 1.2 implementation**, with the corresponding API/specification JAR if using the Apache Standard Taglibs distribution. For Apache Taglibs Standard 1.2.5, `taglibs-standard-spec-1.2.5.jar` and `taglibs-standard-impl-1.2.5.jar` provide the standard tag libraries used here. [Apache distribution notes](https://archive.apache.org/dist/tomcat/taglibs/taglibs-standard-1.2.5/README_bin.txt)

Use one consistent JSTL implementation rather than mixing multiple implementations. Additional libraries are only necessary if you use their associated optional features. **Do not bundle a separate Servlet API JAR in `WEB-INF/lib`**; Tomcat provides the Servlet/JSP APIs.

### 1. Import the project

Clone this repository, then in Eclipse choose **File > Import > Existing Projects into Workspace**. Confirm the project is configured as a Dynamic Web Project targeting Tomcat 9. If Eclipse shows missing libraries, reattach the JARs listed above.

### 2. Configure dependencies

Place the third-party JARs in `src/main/webapp/WEB-INF/lib` if that is the project's configured web content location, and verify they are included in the project's **Java Build Path** and **Deployment Assembly**. Since `*.jar` is ignored by Git, anyone cloning the repository must supply them locally. The deployed WAR must include these runtime libraries under `WEB-INF/lib`.

### 3. Create the database

Execute `database/schema.sql` against your local MySQL instance. It creates `sms_db` and the `users` and `students` tables. This schema is intended for **fresh installations**, not as a migration for an existing populated database.

**No real users or student records are included.** Create local demo ADMIN/TEACHER accounts with password hashes produced by `PasswordUtil.hashPassword(...)`; plaintext passwords in the `users.password` column will **not** authenticate. Account provisioning is a manual setup step in this learning project; there is no public self-registration flow. Never publish real passwords or password hashes from a live database.

### 4. Configure database connection

Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties` (adjust the example path if your repository uses a different location). Fill in the JDBC URL, username, and password using the **exact property keys expected by `DBUtil`**. Keep `db.properties` local and ignored by Git.

The JDBC driver must be available at runtime. The application uses `com.mysql.cj.jdbc.Driver`.

### 4.5 Initial User Account Setup

The database schema intentionally does not include predefined user credentials.

To create the first administrator or teacher account:

Step 1: Locate your JDBC JAR

Find the actual MySQL Connector/J JAR on your computer.

For example:

D:\JavaLibraries\mysql-connector-j-8.x.x.jar

Use your real filename and location.


Ensure MySQL is running.

Step 2: Locate your compiled classes

In Eclipse:

Right-click StudentManagementSystem → Properties → Java Build Path → Source

Look for the default output folder.

It might be:

StudentManagementSystem/build/classes

or another directory.

Use the actual location.

Run with the complete classpath

Open Command Prompt in your project directory.

Use:

java -cp "build\classes;src\main\resources;D:\JavaLibraries\mysql-connector-j-8.x.x.jar" com.sms.setup.UserSetup

Replace the example build path, db.properties location(assuming its src\main\resources else use actual location) and JAR path with your actual one and actual jar filename.

Run com.sms.setup.UserSetup from a terminal.
Enter a username, password, and role.
Start the web application.
Log in using the newly created credentials.

Supported roles(use caps only):

ADMIN: Can manage student records.
TEACHER: Can view and search student records.

Passwords are hashed using the application's PBKDF2 utility before database insertion.

The setup utility is intended for trusted local administrators and must not be exposed as a public web endpoint.

### 5. Run

1. Start MySQL.
2. In Eclipse, run the project on the configured **Tomcat 9** server.
3. Open `http://localhost:8080/StudentManagementSystem/login-page` (adjust the context path if changed).
4. Log in with the demo accounts you initialized locally.

### 6. Export a WAR

Use **Eclipse > Export > WAR file**. Verify that the archive includes compiled classes in `WEB-INF/classes`, JSPs and `web.xml`, and third-party runtime libraries in `WEB-INF/lib`.

**Do not publish a WAR containing real `db.properties` credentials.** A Git-ignored resource can still be copied into a WAR during export. Inspect the archive and use a safe externalized/sanitized configuration for distribution. Deployment on another Tomcat installation requires database configuration and account provisioning.

## Verification checklist

- ADMIN login/logout and TEACHER login/logout
- Student list, literal name/roll-number search, empty search, and long-search rejection
- ADMIN add, edit, delete; TEACHER denied modification
- Duplicate roll number displays conflict feedback; invalid input preserves form values
- Missing/invalid CSRF token rejects modifying requests
- GET requests cannot delete students or log out
- Session expiration and independent browser sessions
- HTTP 400/403/404/500 custom pages; database failure is not mistaken for an empty list

## Security and limitations

This is an educational, locally tested application, **not a production security certification**. It includes PBKDF2 password verification, CSRF protection for authenticated modifying forms, role checks, parameterized SQL, validation, and output escaping. In-memory login throttling resets on server restart and is not distributed. A production deployment also needs HTTPS with Secure/SameSite cookie configuration, login-CSRF review, stronger monitoring, account provisioning/recovery, and deployment-specific secret management. Do not expose the development database to the public internet.


## Key takeaways

- **Manual wiring vs. dependency injection:** Building DAO and service dependencies directly clarified the motivation for IoC containers.
- **Servlet routing vs. a front controller:** Mapping endpoints individually clarified what frameworks such as Spring MVC's `DispatcherServlet` centralize.
- **Separation of concerns:** Replacing plaintext authentication with password-hash verification did not require redesigning JSPs or student CRUD.
- **Defense in depth:** Filters, session controls, validation, parameterized SQL, and output encoding protect different boundaries.
