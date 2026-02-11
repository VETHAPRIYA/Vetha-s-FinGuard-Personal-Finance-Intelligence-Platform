<h1 align="center"> Vetha-s-FinGuard-Personal-Finance-Intelligence-Platform </h1>

<p align="center">
  <img alt="Static Badge" src="https://img.shields.io/badge/Spring%20Boot-darkgreen?style=for-the-badge">
  <img alt="Static Badge" src="https://img.shields.io/badge/React.js-blue?style=for-the-badge">
  <img alt="Static Badge" src="https://img.shields.io/badge/mysql-red?style=for-the-badge">
  <img alt="Static Badge" src="https://img.shields.io/badge/css-purple?style=for-the-badge">
  <img alt="Static Badge" src="https://img.shields.io/badge/jwt-orange?style=for-the-badge">
</p>

## Table of contents

1. [Descripiton](#description)
2. [How to run?](#how-to-run)
3. [Screenshots](#screenshots)

## Description

- Developed a full-stack expense tracking web application using Spring Boot, React.js, and MySQL, facilitating seamless management of day-to-day finances.
- Implemented multi-role functionality with user authentication, enabling secure access for both users and administrators, with features such as sign-in, sign-up, password reset, and email verification.
- Developed intuitive user dashboards, transaction management, upcoming/recurring transactions tracking, monthly summaries, and statistics, budget management.
- Developed categories, users and transactions management for administrators.
- Implemented management capabilities including search, filter and pagination.

## How to run?

### Step 1: Fork and Clone the Repository

1. Fork the repository to your GitHub account.

2. Clone the forked repository to your local machine.

```sh
git clone https://github.com/<your-username>/Fullstack-Expense-Tracker
```

### Step 2: Setting up e-mail and database configurations

- Configure the following credentials in the [`application.properties`](https://github.com/DharshiBalasubramaniyam/Fullstack-Expense-Tracker/blob/main/backend/src/main/resources/application.properties) file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/YOUR_DATABASE_NAME
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.mail.username=YOUR_USERNAME
spring.mail.password=YOUR_PASSWORD
```

### Step 3: Run the backend.

- Run the backend application. It will automatically create the required tables. 
- Add some custom data manually in the [categories](https://github.com/DharshiBalasubramaniyam/Fullstack-Expense-Tracker/blob/7ecea71aaeca4e26a4aafd02fd602abe4d9da67d/backend/src/main/java/com/fullStack/expenseTracker/models/Category.java#L13) table for both [type](https://github.com/DharshiBalasubramaniyam/Fullstack-Expense-Tracker/blob/7ecea71aaeca4e26a4aafd02fd602abe4d9da67d/backend/src/main/java/com/fullStack/expenseTracker/models/TransactionType.java#L13) `expense` and `income`.
- To start as admin, Insert a new user manually with role admin in [`users`](https://github.com/DharshiBalasubramaniyam/Fullstack-Expense-Tracker/blob/7ecea71aaeca4e26a4aafd02fd602abe4d9da67d/backend/src/main/java/com/fullStack/expenseTracker/models/User.java#L20) table.

### Step 4: Run the frontend

1. Navigate to [frontend direcory](https://github.com/DharshiBalasubramaniyam/Fullstack-Expense-Tracker/tree/main/frontend).
```
cd ./frontend
```

2. Install dependencies.
```
npm install
```

3. Run the app.
```
npm start
```

Access the application at [`http://localhost:3000/`](http://localhost:3000/).
To get started create a new account using your email.

# 💰 FinGuard — Personal Finance Intelligence Platform

FinGuard is a full-stack personal finance management platform that helps users securely track expenses, manage transactions, and gain financial insights using a modern web architecture and JWT-based authentication.

Built using **Spring Boot + MySQL + JWT + React (frontend in progress)**.

---

## 🚀 Features

- 🔐 JWT Authentication & Authorization
- 👤 User Registration with Email Verification
- 🔑 Secure Login System
- 🔄 Password Reset Flow
- 📧 Email Verification Codes
- 💸 Expense CRUD APIs (Create, Read, Update, Delete)
- 🧾 User-linked Expenses
- 🛡️ Spring Security Configuration
- 🗄️ MySQL Database Integration
- 📦 Clean layered architecture (Controller → Service → Repository)
- ⚡ RESTful API design
- 🌐 React frontend (in progress)

---

## 🧱 Tech Stack

**Backend**
- Java 17
- Spring Boot 3
- Spring Security
- JWT (jjwt)
- Spring Data JPA
- Hibernate
- MySQL
- Maven

**Frontend**
- React + Vite
- Axios
- Modern JavaScript

---

## 📂 Project Structure

backend/
controllers/
services/
repository/
models/
security/
jwt/
frontend/
react app

---

## 🔐 Authentication Flow

1. User Signup
2. Email verification code generated
3. User verifies account
4. User logs in
5. JWT token issued
6. Token required for protected APIs

---

## 📌 Main API Endpoints

### Auth
POST /mywallet/auth/signup
GET /mywallet/auth/signup/verify
POST /mywallet/auth/signin


### Expenses



GET /mywallet/expenses
POST /mywallet/expenses
PUT /mywallet/expenses/{id}
DELETE /mywallet/expenses/{id}


All expense APIs require:



Authorization: Bearer <JWT_TOKEN>


---

## ⚙️ Setup Instructions

### 1️⃣ Clone



git clone https://github.com/VETHAPRIYA/Vetha-s-FinGuard-Personal-Finance-Intelligence-Platform.git


### 2️⃣ Configure Database

Edit:



backend/src/main/resources/application.properties


Set your MySQL credentials.

---

### 3️⃣ Run Backend

Using IntelliJ:



Run → ExpenseTrackerApplication


Backend runs at:



http://localhost:8080


---

## 🧪 Testing APIs

Use:

- IntelliJ HTTP client
- Postman
- Thunder Client (VS Code)

---

## 📈 Resume Value

This project demonstrates:

- Secure backend design
- JWT security
- Email verification workflows
- REST API development
- Database modeling
- Full-stack integration
- Real-world finance use case

---

## 🛠️ Future Enhancements

- React dashboard UI
- Charts & analytics
- Budget tracking
- AI expense categorization
- PDF report export
- Cloud deployment

---

## 👩‍💻 Author

**Vethapriya**  
FinGuard — Personal Finance Intelligence Platform

