

# 💰 Personal Finance & Budgeting API (Spring Boot)

### 🚀 Overview

This is a **RESTful Backend API** built with Java and Spring Boot designed to help users track their income and expenses, manage categories, and generate financial insights. Unlike a simple "To-Do" app, this project focuses on **relational data mapping**, **security**, and **external API integration**, making it a high-quality portfolio piece for an intermediate Java developer.

### 🎯 Why This Project?

* **Industry Standards:** It uses the "Layered Architecture" (Controller-Service-Repository) used in professional enterprise environments.
* **Security:** Implements JWT-based authentication to demonstrate knowledge of modern web security.
* **Real-World Logic:** Handles complex scenarios like currency conversion, data filtering, and global exception handling.
* **Modern Stack:** Leverages Java 21, Spring Boot 3, and PostgreSQL.

---

### 🗺️ Project Milestones

#### Phase 1: The Foundation (The Skeleton)

* **Project Initialization:** Set up the environment using Spring Initializr and VS Code.
* **Database Connectivity:** Configure PostgreSQL and verify the connection.
* **Core Entity Design:** Build the `Transaction` and `Category` models using JPA annotations.
* **CRUD Operations:** Create endpoints to Add, View, Edit, and Delete transactions.

#### Phase 2: Business Intelligence (The Logic)

* **DTO Pattern:** Implement Data Transfer Objects to decouple the database from the API layer.
* **Advanced Filtering:** Create endpoints that allow users to filter transactions by date range, category, or amount.
* **Validation:** Use Hibernate Validator to ensure data integrity (e.g., "Amount cannot be negative").
* **Global Error Handling:** Build a centralized system to handle errors and return clean, user-friendly JSON messages.

#### Phase 3: Security & Multi-Tenancy (The "Intermediate" Leap)

* **User Management:** Implement User Registration and Login.
* **Spring Security & JWT:** Secure all endpoints so users can only access their own financial records.
* **Password Hashing:** Safely store user credentials using BCrypt.

#### Phase 4: Integrations & Polishing (The "Resume" Finish)

* **External API Integration:** Connect to a real-time Exchange Rate API (like Fixer.io or OpenExchange) to support multi-currency transactions.
* **Automated Documentation:** Set up **Swagger/OpenAPI** so others can test your API via a web UI.
* **Unit Testing:** Write tests using JUnit 5 and Mockito to ensure the business logic is "bug-free."

---

### 🛠️ Tech Stack & Tools

* **Backend:** Java 21, Spring Boot 3
* **Database:** PostgreSQL
* **Security:** Spring Security, JWT (JSON Web Tokens)
* **Documentation:** Swagger UI (SpringDoc)
* **Build Tool:** Maven
* **IDE:** VS Code

---

### 📈 Future Enhancements (Post-MVP)

* **Export to CSV:** Allow users to download their financial reports.
* **Dashboard Logic:** Create an endpoint that returns "Monthly Spend by Category" for pie charts.
* **Dockerization:** Wrap the entire app in a Docker container for easy deployment.

---

**Would you like to start with Phase 1 by creating the `Transaction` entity and setting up your `application.properties` for the database?**