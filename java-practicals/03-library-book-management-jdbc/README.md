# Practical 3

Development of a Library Book Management System using JDBC.

Create a PostgreSQL database named `librarydb` and a `books` table before running.

Example schema:

```sql
CREATE TABLE books (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    issued BOOLEAN NOT NULL DEFAULT FALSE
);
```
