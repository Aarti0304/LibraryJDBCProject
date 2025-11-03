# LibraryJDBCProject

## Overview
 The Library Management System is a Java-based application that manages library operations such as adding new books, issuing books to students, returning books, and maintaining book records.
It demonstrates the use of Java Database Connectivity (JDBC) to connect a Java program with a MySQL database for performing CRUD (Create, Read, Update, Delete) operations.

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

## Technologies used
- Java JDK 8 or higher
- MySQL Server
- MySQL Connector/J (add the JDBC .jar to `lib/` or your classpath)

##Features
➕ Add new books to the library database
📖 View all available books
🧍 Add and manage student records
📕 Issue and return books
🔍 Search books by title or author
🗑️ Delete or update book records
🧾 View issued book history

 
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
e-mail : aartisonawane603@gmail.com
