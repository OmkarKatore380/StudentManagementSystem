# 🎓 Student Management System

A simple **Spring Boot + Thymeleaf + MySQL** web application that allows you to manage students — create, update, view, and delete records.

---

## 🚀 Features
- Add a new student  
- View all students  
- Edit student details  
- Delete a student  
- Responsive UI using Thymeleaf templates  
- Data stored in MySQL database

---

## 🛠️ Technologies Used
- **Backend:** Java, Spring Boot  
- **Frontend:** HTML, CSS, Thymeleaf  
- **Database:** MySQL  
- **Build Tool:** Maven  
- **IDE:** Spring Tool Suite / IntelliJ / VS Code

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the repository
```bash

CREATE DATABASE StudentManagementDB;
spring.application.name=StudentManagement
spring.datasource.url=jdbc:mysql://localhost:3306/StudentManagementDB
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

git clone https://github.com/OmkarKatore380/StudentManagementSystem.git
cd StudentManagementSystem
