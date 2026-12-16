# WorkHub – Employee & HR Management System

WorkHub is a Java-based, console-driven Employee and HR Management System backed by MySQL. It provides core HR operations for managing employees, departments, plants, leave requests, timesheets, and performance reviews.

The project follows a layered architecture using Service Interfaces, Service Implementations, DAO Interfaces, and DAO Implementations to separate business logic from database operations.

## Features

- **Employee Management** – Create, view, update, and delete employee records.
- **Department Management** – Manage departments and associated information.
- **Plant Management** – Maintain plant details.
- **Leave Management** – Submit and manage leave requests, check leave balances, and support manager approval workflows.
- **Timesheet Management** – Record and manage employee working hours with input validation.
- **Performance Reviews** – Create and manage employee reviews with duplicate-review validation.
- **Reporting** – Generate HR reports such as department headcount, employees on leave, overtime summaries, top-rated employees, pending approvals, and salary distribution.
- **Concurrency** – Supports concurrent HR operations using Java concurrency utilities.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| MySQL | Relational database |
| JDBC | Database connectivity |
| Apache Maven | Build and dependency management |
| JUnit 5 | Unit testing |
| Mockito | Mocking and testing dependencies |
| MySQL Connector/J | MySQL JDBC driver |

## Architecture

WorkHub follows a layered architecture to maintain separation of concerns.

```text
                 MainModule
             (Console Interface)
                       |
                       v
              Service Interface
                       |
                       v
           Service Implementation
            (Business Logic)
                       |
                       v
                 DAO Interface
                       |
                       v
             DAO Implementation
                 (JDBC / SQL)
                       |
                       v
               MySQL Database
                  WorkHubDB
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Main Layer | Handles console interaction and user input. |
| Service Interface | Defines the operations available to the application. |
| Service Implementation | Handles business logic, validation, and processing. |
| DAO Interface | Defines database operations. |
| DAO Implementation | Executes SQL queries using JDBC. |
| Database Layer | Stores and manages application data in MySQL. |

### Business Modules

| Module | Service Interface | Service Implementation | DAO Interface | DAO Implementation |
|---|---|---|---|---|
| Employee | IEmployeeService | EmployeeService | IEmployeeDAO | EmployeeDAO |
| Department | IDepartmentService | DepartmentService | IDepartmentDAO | DepartmentDAO |
| Plant | IPlantService | PlantService | IPlantDAO | PlantDAO |
| Leave Request | ILeaveRequestService | LeaveRequestService | ILeaveRequestDAO | LeaveRequestDAO |
| Timesheet | ITimesheetService | TimesheetService | ITimesheetDAO | TimesheetDAO |
| Performance Review | IPerformanceReviewService | PerformanceReviewService | IPerformanceReviewDAO | PerformanceReviewDAO |

## Project Structure

```text
WorkHub/
│
├── src/
│   ├── dao/
│   │   ├── Service Interfaces
│   │   ├── DAO Interfaces
│   │   └── DAO Implementations
│   │
│   ├── service/
│   │   ├── Service Implementations
│   │   ├── ReportGenerator.java
│   │   └── ConcurrencyManager.java
│   │
│   ├── entity/
│   │   └── Domain and Model Classes
│   │
│   ├── exception/
│   │   └── Custom Exceptions
│   │
│   ├── main/
│   │   └── MainModule.java
│   │
│   ├── database/
│   │   └── schema.sql
│   │
│   ├── util/
│   │   └── DBConnection.java
│   │
│   └── test/
│       └── java/
│           ├── entity/
│           └── service/
│
├── lib/
├── pom.xml
└── README.md
```

## Prerequisites

Ensure the following software is installed:

- JDK 21
- Apache Maven
- MySQL Server
- MySQL Workbench (optional)
- Visual Studio Code or IntelliJ IDEA (optional)

Verify installations:

```bash
java -version
mvn -version
mysql --version
```

## Database Setup

1. Start your MySQL server.
2. Open MySQL Workbench or the MySQL command-line client.
3. Execute the SQL script:

```text
src/database/schema.sql
```

4. The script creates the `WorkHubDB` database and the required tables.
5. Configure the database connection in `db.properties`.

### Database Configuration

Locate:

```text
src/main/resources/db.properties
```

Configure your MySQL credentials:

```properties
db.url=jdbc:mysql://localhost:3306/WorkHubDB?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

**Security:** Do not upload actual database credentials to a public GitHub repository.

## Build and Run

Open a terminal in the project directory containing `pom.xml`.

### 1. Compile the Project

```bash
mvn clean compile
```

### 2. Run Unit Tests

```bash
mvn test
```

### 3. Run the Application

Run the main class:

```text
main.MainModule
```

You can run it through your IDE after compiling the project and configuring the required dependencies.

Ensure MySQL is running and `db.properties` is correctly configured.

## Testing

The project uses:

- **JUnit 5** for unit testing.
- **Mockito** for mocking dependencies and testing service-layer functionality.

Execute all tests:

```bash
mvn clean test
```

The test suite covers entity operations, service logic, leave approval, performance reviews, reporting, and database-related functionality.

## Design Principles

- **Separation of Concerns:** Different layers handle user interaction, business logic, and database operations.
- **Abstraction:** Interfaces define contracts between application components.
- **Loose Coupling:** Services depend on DAO interfaces rather than concrete database implementations.
- **Validation:** Business rules are checked before database operations.
- **Maintainability:** Modular structure makes the application easier to extend and test.
- **Testability:** Mockito enables isolated testing of service components.

## Future Enhancements

- Improve transaction management for operations involving multiple database updates.
- Introduce structured application logging.
- Expand integration testing with a dedicated test database.
- Externalize sensitive configuration using environment variables.
- Extend HR reporting and analytics capabilities.

## Author

**WorkHub – Employee & HR Management System**

A Java and MySQL project demonstrating Object-Oriented Programming, layered architecture, JDBC, database management, unit testing, and multithreading.
