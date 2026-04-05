# Practical 6

Create a Login Validation Servlet using JDBC and HttpSession.

This version is converted to Spring Boot so it can run from VS Code without Tomcat.

Use PostgreSQL and create a table like:

```sql
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);
```

Run with:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8082"
```

Then open:

```text
http://localhost:8082/login.html
```
