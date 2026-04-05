# Java Practicals 1 to 10

This folder contains a clean, numbered structure for all 10 practicals.

## Structure

1. `01-notification-popup-awt`
2. `02-simple-text-editor-awt`
3. `03-library-book-management-jdbc`
4. `04-rmi-remote-string-analyzer`
5. `05-feedback-form-servlet`
6. `06-login-validation-servlet`
7. `07-contact-form-mvc`
8. `08-personalized-jsp`
9. `09-online-examination-system`
10. `10-hibernate-user-insertion`

## Run Guide

### 1. Notification Popup AWT

```powershell
cd .\01-notification-popup-awt
javac -d out src\practical1\NotificationPopupAWT.java
java -cp out practical1.NotificationPopupAWT
```

### 2. Simple Text Editor AWT

```powershell
cd .\02-simple-text-editor-awt
javac -d out src\practical2\SimpleTextEditorAWT.java
java -cp out practical2.SimpleTextEditorAWT
```

### 3. Library Book Management JDBC

```powershell
cd .\03-library-book-management-jdbc
javac -d out src\practical3\LibraryBookManagement.java
java -cp "out;$env:USERPROFILE\.m2\repository\org\postgresql\postgresql\42.7.5\postgresql-42.7.5.jar" practical3.LibraryBookManagement
```

### 4. RMI Remote String Analyzer

```powershell
cd .\04-rmi-remote-string-analyzer
javac -d out src\practical4\*.java
```

Start the server:

```powershell
java -cp out practical4.StringAnalyzerServer
```

Run the client in another terminal:

```powershell
java -cp out practical4.StringAnalyzerClient
```

### 5. Feedback Form

```powershell
cd .\05-feedback-form-servlet
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

Open `http://localhost:8081/feedback.html`

### 6. Login Validation

```powershell
cd .\06-login-validation-servlet
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8082"
```

Open `http://localhost:8082/login.html`

### 7. Contact Form MVC

```powershell
cd .\07-contact-form-mvc
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8083"
```

Open `http://localhost:8083/contact.html`

### 8. Personalized JSP Flow

```powershell
cd .\08-personalized-jsp
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8084"
```

Open `http://localhost:8084/login.html`

### 9. Online Examination System

```powershell
cd .\09-online-examination-system
mvn spring-boot:run "-Dspring-boot.run.arguments=--server.port=8085"
```

Open `http://localhost:8085/login.html`

Login credentials:
- username: `student`
- password: `1234`

### 10. Hibernate User Insertion

```powershell
cd .\10-hibernate-user-insertion
mvn compile
mvn exec:java
```

## Notes

- Practicals `05` to `09` were converted to Spring Boot so they run directly from VS Code without Tomcat.
- PostgreSQL is used for practicals `03`, `06`, and `10`.
- Your original Eclipse projects are still untouched in `eclipse-workspace`.
