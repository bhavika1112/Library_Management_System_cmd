# Library Management System (Java + JDBC)

A console-based **Library Management System** developed in Java using **JDBC** and **MySQL**. It allows students and admins to manage library operations such as login, registration, and book transactions.

## 🔧 Technologies Used
- Java (Core + JDBC)
- MySQL (Database)
- Command-line interface (CLI)

## 📌 Features
### 👨‍🎓 Student:
- Register as a new student
- Login using student ID and password
- View personal details
- Issue and return books (via `studentCallMe()` function)

### 🧑‍💼 Admin:
- Register as a new admin
- Login using admin username and password
- Access admin dashboard (`adminCallMe()` function)
- Manage student and book data

## 🗂️ Project Structure
- `MainLMS.java` – Entry point of the application
- `Login` class – Handles login verification for both students and admins
- `Input` class – Handles user registration (sign up)
- `DBConnect` class – Manages database connection *(you must define this)*
- `Admin.java` – Admin-specific functions *(you must define this)*
- `Student.java` – Student-specific functions *(you must define this)*

## 🛠️ Setup Instructions
1. Clone the repository:
   ```bash
   git clone https://github.com/bhavika1112/Library_Management_System_cmd.git
