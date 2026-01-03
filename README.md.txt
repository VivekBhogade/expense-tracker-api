# 💰 Corporate Expense Tracker API

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3-green)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Security](https://img.shields.io/badge/Spring_Security-JWT-red)

A production-grade RESTful API for managing corporate expenses, built with the **Standard Layered Architecture**.
This project demonstrates a secure, containerized backend capable of handling authentication, role-based access control, and data validation.

---

## 🚀 Key Features

* **Stateless Authentication:** Implemented **JWT (JSON Web Tokens)** for secure, stateless login.
* **Role-Based Security:** Custom Spring Security configuration (AuthN & AuthZ).
* **Containerization:** Fully Dockerized application with **Docker Compose** for instant deployment.
* **Data Integrity:** Bean Validation (`@NotNull`, `@Min`) prevents invalid data entry.
* **User Experience:** Global Exception Handling transforms Java stack traces into clean JSON error messages.
* **Relational Data:** Complex 1-to-Many relationship (User → Expenses) managed via JPA/Hibernate.

---

## 🛠️ Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 3
* **Database:** MySQL 8.0
* **Security:** Spring Security & JJWT
* **DevOps:** Docker & Docker Compose
* **Build Tool:** Maven

---

## 🏃 How to Run (The Easy Way)

Prerequisites: **Docker Desktop** installed.

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/YOUR_USERNAME/expense-tracker.git](https://github.com/YOUR_USERNAME/expense-tracker.git)
    cd expense-tracker
    ```

2.  **Build & Run**
    ```bash
    docker-compose up --build
    ```

3.  **Access the API**
    The app will start on `http://localhost:8080`.

---

## 🔌 API Endpoints

### Authentication
| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Create a new user | Public |
| `POST` | `/api/auth/login` | Login & get JWT Token | Public |

### Expenses
*(Requires `Authorization: Bearer <TOKEN>` header)*

| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/expenses` | Get current user's expenses | User |
| `POST` | `/api/expenses` | Add a new expense | User |
| `DELETE` | `/api/expenses/{id}` | Delete an expense | User |

---

## 📂 Project Structure

```text
src/main/java/com/expense_tracker
├── config       # Security Configuration (FilterChain)
├── controller   # REST Controllers (API Layer)
├── entity       # Database Models (JPA Entities)
├── exception    # Global Exception Handling
├── repository   # Data Access Layer (Interfaces)
├── security     # JWT Filters & UserDetails Logic
└── service      # Business Logic