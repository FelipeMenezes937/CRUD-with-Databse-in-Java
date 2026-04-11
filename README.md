# Sistema de Cadastro de Clientes

Java JDBC application with PostgreSQL database for client management.

## About

Console application developed in Java using JDBC for communication with PostgreSQL database. The system performs basic CRUD operations (Create, Read, Update, Delete) for client registration management.

## Features

- Register clients (name and age)
- List all registered clients
- Edit existing client data
- Delete client by ID
- Terminal interaction
- Data persistence in PostgreSQL database

## Technologies

- Java
- JDBC
- PostgreSQL

## Database Schema

```sql
CREATE TABLE public.tab_cadastro (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    idade INT NOT NULL
);
```

## Prerequisites

- Java JDK installed
- PostgreSQL installed and running
- PostgreSQL JDBC driver configured in the project

## Configuration

1. Clone the repository:
```bash
git clone https://github.com/FelipeMenezes937/CRUD-with-Database-in-Java.git
```

2. Configure the `FabricaConexao` class with your database credentials:
- URL
- Username
- Password

3. Create the table in the database using the SQL script provided

4. Run the `SistemaCadastro` class

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── application/
│   │       ├── SistemaCadastro.java   # Main application
│   │       └── model/
│   │           └── Cliente.java       # Client model
│   └── resources/
└── test/
```

## Technical Notes

- Separation between application logic and data access
- Persistence via JDBC
- Console application

## Author

Project developed for study and practice purposes in Java, JDBC and PostgreSQL.