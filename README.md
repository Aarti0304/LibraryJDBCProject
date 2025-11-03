# LibraryJDBCProject

## Overview
A simple Java console-based Library Management System using JDBC and MySQL.
This project supports adding, viewing, issuing, and returning books.

## Project Structure
```
LibraryJDBCProject/
├── src/
│   └── LibraryManagement.java
├── database/
│   └── librarydb.sql
├── lib/
│   └── mysql-connector-j.jar (not included; add manually)
└── README.md
```

## Requirements
- Java JDK 8 or higher
- MySQL Server
- MySQL Connector/J (add the JDBC .jar to `lib/` or your classpath)

## Database Setup
Run the SQL file `database/librarydb.sql` in your MySQL server:
```sql
-- contents of librarydb.sql
CREATE DATABASE IF NOT EXISTS librarydb;
USE librarydb;

CREATE TABLE IF NOT EXISTS books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    author VARCHAR(100),
    isIssued BOOLEAN DEFAULT FALSE
);
```

## How to Run
1. Add the MySQL Connector/J `.jar` to the `lib/` folder or your project's classpath.
2. Update MySQL credentials in `src/LibraryManagement.java`:
```java
static final String USER = "root";
static final String PASSWORD = "your_password";
```
3. Compile and run from the project `src` folder:
```bash
javac LibraryManagement.java
java LibraryManagement
```

## Author
Aarti
