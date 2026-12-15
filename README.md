# FinTrack -- Personal Finance Management System

FinTrack is a full-stack personal finance management application planned
to help users record and understand their income and expenses, manage
budgets, track savings goals, and review their financial activity
through a dashboard.

> **Development status:** FinTrack is under active development. The
> current repository contains the Spring Boot backend foundation and
> expense CRUD functionality. The React frontend and the other features
> listed in the roadmap are planned or in progress; they should not be
> considered implemented until added to the codebase.

------------------------------------------------------------------------

## Table of Contents

-   [Project Overview](#project-overview)
-   [Objectives](#objectives)
-   [Planned Features](#planned-features)
-   [Technology Stack](#technology-stack)
-   [System Architecture](#system-architecture)
-   [Repository Structure](#repository-structure)
-   [Current Backend Features](#current-backend-features)
-   [Getting Started](#getting-started)
-   [Backend API](#backend-api)
-   [Database Design](#database-design)
-   [Testing](#testing)
-   [Development Roadmap](#development-roadmap)
-   [Security Notes](#security-notes)
-   [Author](#author)

## Project Overview

Managing personal finances can be difficult when income, expenses,
budgets, and savings are tracked in different places. FinTrack aims to
bring these activities together in one application.

The planned application will allow users to:

-   Record and categorize income and expenses.
-   Review transaction history and monitor their available balance.
-   Set budgets and track spending against them.
-   Create savings goals and record contributions.
-   View financial summaries and reports through a dashboard.

The project is being developed incrementally, beginning with a REST API
and database integration.

## Objectives

-   Build a practical full-stack application using Java and modern web
    technologies.
-   Apply layered backend architecture and REST API design.
-   Store and retrieve financial records using PostgreSQL.
-   Implement secure user authentication and user-specific financial
    data access.
-   Present financial information through a clear and responsive user
    interface.

## Planned Features

The following is the intended product scope. Features not listed under
**Current Backend Features** are planned and may not yet be implemented.

### 1. User Accounts and Authentication

-   User registration and login.
-   Secure password hashing.
-   Authentication using JSON Web Tokens (JWT).
-   User-specific access to financial records.

### 2. Income and Expense Management

-   Add, view, update, and delete transactions.
-   Distinguish between income and expenses.
-   Assign categories to transactions.
-   Record transaction dates and descriptions.
-   Review transaction history.
-   Filter transactions by date, type, or category.

### 3. Budget Management

-   Create budgets for selected categories and periods.
-   Track spending against budget limits.
-   View remaining budget amounts.
-   Identify when spending approaches or exceeds a limit.

### 4. Savings Goals

-   Create savings goals with target amounts and dates.
-   Record contributions towards goals.
-   Track progress towards each goal.

### 5. Dashboard and Reports

-   View total income, total expenses, and balance.
-   Review recent transactions.
-   View spending summaries by category.
-   Display budget and savings progress.
-   Generate financial summaries and reports.

## Technology Stack

  Area                      Technology
  ------------------------- -----------------------------
  Backend language          Java 21
  Backend framework         Spring Boot
  API                       REST API
  Persistence               Spring Data JPA / Hibernate
  Database                  PostgreSQL
  Build tool                Maven Wrapper
  Frontend                  React
  Frontend styling          Tailwind CSS
  API communication         HTTP / JSON
  API testing               Postman
  Version control           Git and GitHub
  Planned backend testing   JUnit 5 and Mockito

The stack and implementation may evolve as development progresses.

## System Architecture

The planned application follows a client-server architecture:

``` text
React Frontend
      |
      | HTTP requests / JSON responses
      v
Spring Boot REST API
      |
      +-- Controller Layer
      |
      +-- Service Layer
      |
      +-- Repository Layer
      |
      v
PostgreSQL Database
```

### Backend Layers

-   **Controller:** Receives HTTP requests and returns API responses.
-   **Service:** Contains application and business logic.
-   **Repository:** Handles database operations through Spring Data JPA.
-   **Entity:** Represents persistent database data.
-   **DTO:** Defines the data accepted by or returned from API
    operations.
-   **Exception handling:** Provides consistent error responses.

## Repository Structure

The repository currently contains the backend project. The intended
full-stack structure is:

``` text
FinTrack/
├── backend/
│   ├── .mvn/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/fintrack/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── FintrackBackendApplication.java
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── ...
├── frontend/                 # Planned React application
│   └── ...
└── README.md
```

**Current repository note:** The backend files are currently at the
repository root, rather than inside a `backend/` subfolder. The
structure above shows the intended organization once the frontend is
added and the project structure is arranged.

## Current Backend Features

The current backend implementation includes:

-   Expense creation.
-   Retrieval of all expenses.
-   Updating an expense by ID.
-   Deleting an expense by ID.
-   Request validation for required title and category, and a positive
    amount.
-   Service, repository, controller, entity, and DTO layers.
-   PostgreSQL persistence.
-   Basic exception handling for an expense that cannot be found.
-   A simple API health/check endpoint.

## Getting Started

### Prerequisites

Install:

-   JDK 21.
-   PostgreSQL.
-   Git.

A REST client such as Postman is useful for testing the API.

### 1. Clone the repository

``` bash
git clone https://github.com/Shanipaba03/Fintrack-Personal-Finance-Management-System.git
cd Fintrack-Personal-Finance-Management-System
```

### 2. Create the PostgreSQL database

Open PostgreSQL (for example, using pgAdmin or `psql`) and create a
database:

``` sql
CREATE DATABASE fintrack_db;
```

### 3. Configure the backend database connection

Create the following file locally:

`src/main/resources/application.properties`

This file is intentionally excluded from version control because it
contains local database credentials.

Add the configuration below and replace the username and password with
your own PostgreSQL credentials:

``` properties
spring.application.name=fintrack-backend
spring.datasource.url=jdbc:postgresql://localhost:5432/fintrack_db
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_POSTGRES_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Do not commit real passwords, API keys, or other secrets.

### 4. Run the backend

From the repository root, run the following command on Windows
PowerShell:

``` powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

``` bash
./mvnw spring-boot:run
```

The backend should be available at:

`http://localhost:8080`

### 5. Check the API

Send a GET request to:

``` http
GET http://localhost:8080/api/hello
```

The current endpoint should return:

``` text
Welcome to FinTrack API!
```

## Backend API

Base URL:

`http://localhost:8080`

  Method   Endpoint               Description
  -------- ---------------------- -------------------------------
  GET      `/api/hello`           Check that the API is running
  POST     `/api/expenses`        Create an expense
  GET      `/api/expenses`        Retrieve all expenses
  PUT      `/api/expenses/{id}`   Update an expense
  DELETE   `/api/expenses/{id}`   Delete an expense

### Create an expense

**Request**

``` http
POST /api/expenses
Content-Type: application/json
```

**JSON body**

``` json
{
  "title": "Lunch",
  "amount": 1500.00,
  "category": "Food"
}
```

### Update an expense

**Request**

``` http
PUT /api/expenses/1
Content-Type: application/json
```

**JSON body**

``` json
{
  "title": "Dinner",
  "amount": 2500.00,
  "category": "Food"
}
```

### Delete an expense

``` http
DELETE /api/expenses/1
```

The API validates incoming expense data. For example, the title and
category are required, and the amount must be greater than zero.

## Database Design

PostgreSQL is the planned relational database for FinTrack.

The current backend uses an `expenses` table managed through
JPA/Hibernate.

The following entities are part of the planned broader application
design and may be introduced as the relevant features are developed:

-   `users`
-   `categories`
-   `transactions`
-   `budgets`
-   `savings_goals`
-   `savings_contributions`

The final schema and relationships may change during implementation.

## Testing

The API can currently be tested manually using Postman or another REST
client.

Planned automated testing includes:

-   Unit tests for service-layer business logic using JUnit 5 and
    Mockito.
-   API and integration tests for backend endpoints.
-   Validation and error-handling tests.

## Development Roadmap

  Phase   Scope                                          Status
  ------- ---------------------------------------------- -------------
  1       Spring Boot setup and PostgreSQL connection    Completed
  2       Expense CRUD REST API                          Completed
  3       DTO validation and basic exception handling    Completed
  4       Service-layer architecture                     Completed
  5       Improve project structure and backend design   In progress
  6       User registration, login, and JWT security     Planned
  7       Income and transaction management              Planned
  8       React frontend                                 Planned
  9       Dashboard, budgets, and savings goals          Planned
  10      Reports, analytics, and automated tests        Planned

Statuses should be updated as each feature is implemented and tested.

## Security Notes

-   `application.properties` is excluded from Git tracking to help
    prevent accidental publication of local database credentials.
-   Use your own local database username and password.
-   Never commit passwords, tokens, private keys, or other secrets.
-   Authentication, authorization, and user-specific data protection are
    planned features and should be implemented before using the
    application with real personal financial data.

## Author

**Shanipaba Jayasiri**

-   GitHub: [@Shanipaba03](https://github.com/Shanipaba03)
-   Project repository: [FinTrack -- Personal Finance Management
    System](https://github.com/Shanipaba03/Fintrack-Personal-Finance-Management-System)

------------------------------------------------------------------------

FinTrack is an educational portfolio project developed to practise
full-stack application development, REST API design, Java Spring Boot,
and database integration.
