# KultStyle - Fashion E-Commerce Web Application

## Overview

KultStyle is a full-stack fashion e-commerce web application developed using Java technologies following the MVC (Model-View-Controller) architecture.  
The application allows users to browse fashion products, manage cart and wishlist, place orders, and view order history with an elegant modern UI.

---

# Technologies Used

## Frontend
- HTML5
- CSS3
- JavaScript
- JSP (Java Server Pages)

## Backend
- Java
- Servlets
- JDBC

## Database
- MySQL

## Server
- Apache Tomcat 10

## Build Tool
- Maven

## Architecture
- MVC Architecture

---

# Features

## User Module
- User Registration
- User Login & Logout
- Session Management
- Profile Management

## Product Module
- View Products
- Product Categories
- Product Details Page
- Dynamic Product Images
- Size Selection
- Stock Availability based on Size

## Cart Module
- Add to Cart
- Update Quantity
- Remove from Cart
- Dynamic Total Calculation

## Wishlist Module
- Add to Wishlist
- Remove from Wishlist

## Order Module
- Checkout Functionality
- Place Order
- View My Orders
- Order Details Page

## UI Features
- Responsive Fashion UI
- Pastel Luxury Theme
- Hero Banner
- Dynamic Product Cards
- Login Popup on Scroll
- About & Contact Popup Modals

---

# Project Structure

```text
KultStyle/
│
├── src/main/java/
│   ├── controller/
│   ├── dao/
│   │   ├── interfaces/
│   │   └── implementations/
│   ├── model/
│   └── util/
│
├── src/main/webapp/
│   ├── assets/
│   │   ├── css/
│   │   ├── images/
│   │   └── js/
│   ├── WEB-INF/
│   │   └── views/
│   │       ├── common/
│   │       └── customer/
│
├── pom.xml
└── README.md
```

---

# Database Tables

- users
- products
- categories
- product_sizes
- cart
- cart_items
- wishlist
- orders
- order_items

---

# MVC Architecture

## Model
Contains:
- DAO Classes
- Model Classes
- Database Operations

Examples:
- ProductDAO
- UserDAO
- CartDAO

---

## View
Contains:
- JSP Pages
- HTML/CSS
- JavaScript

Examples:
- home.jsp
- products.jsp
- login.jsp
- cart.jsp

---

## Controller
Contains:
- Servlet Classes

Examples:
- LoginController
- ProductController
- CartController
- CheckoutController

---

# How to Run the Project

## Step 1
Clone the repository

```bash
git clone https://github.com/your-username/KultStyle.git
```

## Step 2
Import project into Eclipse as:
- Existing Maven Project

## Step 3
Configure MySQL database

Create database:

```sql
CREATE DATABASE kultstyle;
```

Import all SQL tables and insert queries.

---

## Step 4
Update database credentials in:

```text
DBConnection.java
```

```java
private static final String URL = "jdbc:mysql://localhost:3306/kultstyle";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_password";
```

---

## Step 5
Run project on Apache Tomcat Server

Open browser:

```text
http://localhost:8080/Kultstyle/home
```

---

# Future Enhancements

- Admin Dashboard
- Online Payment Gateway
- Product Search
- Product Reviews
- Email Notifications
- Responsive Mobile UI
- AI-Based Recommendations

---

# Author

## Shivaani Sukumar

Fashion E-Commerce Web Application Project  
Built using Java, JSP, Servlets, JDBC, MySQL & MVC Architecture.
