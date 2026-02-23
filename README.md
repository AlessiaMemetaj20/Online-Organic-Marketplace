
# 🌿 Organic Marketplace

A modern full-stack web application built with Spring Boot that simulates an organic 
products marketplace.
The platform allows users to browse organic products, register accounts, 
authenticate securely, and manage orders through a protected admin panel.

---

## 📌 Project Purpose

This project was built to demonstrate:

- Backend development with Spring Boot
- Database integration using JPA & H2
- Authentication & authorization with Spring Security
- MVC architecture using Thymeleaf
- Clean layered architecture (Controller – Service – Repository)

It represents a portfolio-ready example of a small e-commerce system.

---

## 🚀 Features

### 👤 User
- Register account
- Login with secure BCrypt password encryption
- Browse products
- Filter products by category
- View product details

### 🔐 Security
- Role-based authentication (USER / ADMIN)
- Protected admin endpoints
- BCrypt password hashing
- Custom UserDetailsService implementation

### 🛠 Admin
- Access admin-only routes
- Manage products
- View orders

---

## 🧱 Tech Stack

- Java 21
- Spring Boot 4
- Spring Security
- Spring Data JPA
- H2 Database
- Thymeleaf
- Bootstrap 5
- Maven

---

## 🗄 Database

In-memory H2 database with:

- Seeded products
- Role-based users
- BCrypt password storage

---

## 🖥 Application Screenshots

### Home
![Home](src/screenshots/home.png)

### Products
![Products](src/screenshots/products.png)

### Product Details
![Product Details](src/screenshots/productdetails.png)

### Cart
![Cart](src/screenshots/cart.png)

### Login
![Login](src/screenshots/login.png)

### Admin - Products
![Admin Products](src/screenshots/adminproducts.png)

### Admin - Orders
![Admin Orders](src/screenshots/adminorders.png)

---

## ▶️ How to Run

1. Clone the repository
2. Run:

```bash
mvn spring-boot:run
```

3. Open:
```
http://localhost:8080
```

---

## 👩‍💻 Author

Built as a portfolio project demonstrating backend & full-stack capabilities with Spring Boot.