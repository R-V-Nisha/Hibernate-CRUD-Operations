
# Hibernate CRUD Operations

## Project Description
This project demonstrates CRUD (Create, Read, Update, Delete) operations using Java, Hibernate ORM, Maven, and PostgreSQL.

It demonstrates how to perform database operations using Hibernate Session and Transaction.

## Technologies Used
- Java 17
- Hibernate ORM 6.5.2.Final
- PostgreSQL
- Maven
- Jakarta Persistence API

## Features
- Create: Insert a new Alien record into the database.
- Read: Retrieve Alien details using the primary key.
- Update: Modify existing Alien details.
- Delete: Remove an Alien record from the database.

## Project Structure

```text
Hibernate-CRUD-Operations/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── hibernet/
│       │           ├── Alien.java
│       │           └── Main.java
│       │
│       └── resources/
│           └── hibernate.cfg.xml
│
├── pom.xml
├── .gitignore
└── README.md
```

## Database Configuration
- Database: PostgreSQL
- Database Name: hibernate
- Table: Alien (created/managed by Hibernate)

Configure your PostgreSQL username and password in `hibernate.cfg.xml` before running the project.

**Note:** Do not upload your actual database password to GitHub.

## How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse or IntelliJ IDEA as a Maven project.
3. Configure PostgreSQL database credentials.
4. Ensure the required Maven dependencies are available.
5. Run the `Main.java` file.
6. Check the console output and PostgreSQL database to verify CRUD operations.

## Author
Nisha

## Project Status
Completed
