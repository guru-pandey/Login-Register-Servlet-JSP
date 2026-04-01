# 🔐 Servlet-Based Login & Registration System

A simple and professional **Java Web Application** that demonstrates **User Registration, Login, and Logout functionality** using:

- **Servlets**
- **JSP**
- **JDBC**
- **PostgreSQL**
- **DAO Design Pattern**

This project is built following **industry-level practices** like layered architecture, separation of concerns, and clean code structure.

---

## 📌 Project Overview

This project allows users to:

- 📝 Register a new account  
- 🔑 Login with valid credentials  
- 🚪 Logout securely  
- 👤 Maintain session-based authentication  

It demonstrates how real-world Java web applications handle **authentication and database interaction**.

---

## ⚙️ Tech Stack

### 🔹 Frontend
- HTML
- CSS
- JSP (Java Server Pages)

### 🔹 Backend
- Java Servlets
- JDBC (Java Database Connectivity)

### 🔹 Database
- PostgreSQL

### 🔹 Server
- Apache Tomcat (or any Servlet container)

---

## 🏗️ Project Architecture

This project follows a **layered architecture**:

```
Presentation Layer (JSP)
        ↓
Controller Layer (Servlets)
        ↓
DAO Layer (Database Logic)
        ↓
Database (PostgreSQL)
```

### 🔹 Explanation

- **JSP (View)** → Handles UI and user interaction  
- **Servlet (Controller)** → Handles request/response logic  
- **DAO Layer** → Handles database operations  
- **Model (POJO)** → Carries data between layers  

---

## 📂 Project Structure

```
src/
 └── main/
     ├── java/
     │   ├── dao/
     │   │   ├── User.java
     │   │   ├── UserDao.java
     │   │   └── UserDaoImplementation.java
     │   │
     │   ├── servlet/
     │   │   ├── LoginServlet.java
     │   │   ├── LogoutServlet.java
     │   │   └── RegisterServlet.java
     │   │
     │   └── util/
     │       └── DBUtils.java
     │
     └── webapp/
         ├── index.jsp
         ├── login.jsp
         ├── register.jsp
         ├── welcome.jsp
         └── style.css
```

---

## 🔄 Application Flow

### 📝 1. Registration Flow

1. User fills form in `register.jsp`  
2. Request goes to `RegisterServlet`  
3. Servlet creates `User` object  
4. Calls DAO layer:  
   - Check if user exists  
   - Insert new user into DB  
5. Redirect to login page with message  

---

### 🔑 2. Login Flow

1. User enters credentials in `login.jsp`  
2. Request goes to `LoginServlet`  
3. DAO validates user from database  
4. If valid:  
   - Session created  
   - Redirect to `welcome.jsp`  
5. If invalid:  
   - Error message shown  

---

### 👤 3. Session Handling

- `HttpSession` is used to store:
```
username
```
- Session persists across multiple requests  

---

### 🚪 4. Logout Flow

- Session is invalidated  
- User is redirected to login page  

---

## 🧠 Key Concepts Used

### ✅ DAO Pattern
- Separates database logic from business logic  
- Improves maintainability and scalability  

### ✅ PreparedStatement
- Prevents SQL Injection  
- Handles dynamic queries safely  

### ✅ Session Management
- Uses `HttpSession`  
- Maintains user state across requests  

### ✅ MVC Concept (Basic)
- Model → `User.java`  
- View → JSP pages  
- Controller → Servlets  

---

## 🗄️ Database Configuration

### 🔹 Database: PostgreSQL

```sql
CREATE DATABASE user_db;

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    user_name VARCHAR(100) UNIQUE,
    email VARCHAR(200),
    password VARCHAR(200) NOT NULL
);   
```

---

### 🔹 DB Connection (DBUtils.java)

```java
String url = "jdbc:postgresql://localhost:5432/user_db";
String user = "postgres";
String password = "0000";
```

---

## 🚀 How to Run the Project

1. Install:
   - JDK 8+
   - Apache Tomcat
   - PostgreSQL

2. Clone the repository:
```bash
git clone https://github.com/guru-pandey/Login-Register-Servlet-JSP.git
```

3. Import project into IDE (IntelliJ / Eclipse)

4. Configure database:
   - Create DB & table  
   - Update credentials in `DBUtils.java`  

5. Add PostgreSQL JDBC Driver  

6. Deploy on Tomcat server  

7. Run application:
```
http://localhost:8080/your-project-name/
```

---

## ✨ Features

- ✔ Clean layered architecture  
- ✔ DAO pattern implementation  
- ✔ Secure login using PreparedStatement  
- ✔ Session-based authentication  
- ✔ Proper error handling  
- ✔ Simple and clean UI  

---

## ⭐ If you like this project

Give it a ⭐ on GitHub and share it!
