# Employee Attendance Management System
![Spring Boot Banner](image/Pasted%20image.png)

A backend application built using Spring Boot and MySQL to manage employees and track daily attendance with duplicate prevention and monthly reporting.

---

## 🚀 Features

- Create and view employees
- Mark daily attendance (PRESENT / ABSENT)
- Prevent duplicate attendance for the same employee on the same day
- Monthly attendance report (count of PRESENT days)
- Global exception handling with proper HTTP status codes
- Clean layered architecture (Controller–Service–Repository)
---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- REST APIs
- Maven
---

## 📌 API Endpoints

### Employee APIs
- **POST** `/employees`  
  Create a new employee

- **GET** `/employees`  
  Get all employees

### Attendance APIs
- **POST** `/attendance/mark`  
  Mark attendance for an employee  
  **Params:** `employeeId`, `status (PRESENT / ABSENT)`

- **GET** `/attendance/monthly`  
  Get monthly present count  
  **Params:** `employeeId`, `month`, `year`

---

## ⚙️ How to Run Locally

1. Clone the repository
   ```bash
   git clone https://github.com/<your-username>/Employee-Attendance-Management.git
