# Hibernate Student Management

## 📌 Project Overview

This project demonstrates Hibernate ORM integration with Java to perform Student entity persistence operations using MySQL Database. It uses Maven for dependency management and Lombok to reduce boilerplate code.

## 🛠️ Technologies Used

- Java
- Hibernate ORM 5.6.15.Final
- Maven
- MySQL 8
- JDBC
- Lombok

## 📂 Project Structure

```text
Hibernate-Student-Management
│
├── Student.java
├── StudentMain.java
├── hibernate.cfg.xml
└── README.md
```

- `Student.java` and `StudentMain.java` – Java classes.
- `hibernate.cfg.xml` – Hibernate configuration file.

## 🗄️ Database Setup

**Database Name:** `studentdb`

Create the database using the following SQL query:

```sql
CREATE DATABASE studentdb;
```

## ⚙️ Hibernate Configuration

The `hibernate.cfg.xml` file is used to configure Hibernate and establish a connection with the MySQL database.

It contains:

- Database connection URL
- Database username and password
- JDBC driver class
- Hibernate dialect
- SQL query display settings
- Automatic table creation and update configuration
- Student entity mapping

Update the database username and password according to your local MySQL configuration before running the project.

## 🔄 Hibernate Operations

- Configuring Hibernate using `hibernate.cfg.xml`.
- Creating SessionFactory and Session.
- Mapping Student entity with the database table.
- Managing database transactions.
- Saving student records using Hibernate.
- Automatically generating and updating database tables using Hibernate.

## 👨‍💻 Author

Diksha Ghogare

## 📁 Project Type

Hibernate ORM Project
