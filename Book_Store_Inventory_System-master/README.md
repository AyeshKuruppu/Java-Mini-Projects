# 📚 Book Store Management System

## 📌 Project Overview

The **Book Store Management System** is a Java-based desktop application developed to manage bookshop operations efficiently.

The system provides separate functionalities for administrators and customers, including book registration, customer management, book issue and return operations, user authentication, and transaction history management.

The application is developed using Java Swing for the graphical user interface and MySQL for database connectivity.

## ✨ Key Features

### 👨‍💼 Admin Management
- Admin login authentication.
- Admin dashboard.
- View customer details.
- Register new books.
- Manage book details.
- Manage book issue and return records.
- View transaction history.
- Manage PIN changes.

### 👤 Customer Management
- Customer registration.
- Customer login.
- Customer account management.
- View available book details.
- Access customer-related services.

### 📖 Book Management
- Register new books.
- Automatically generate Book IDs.
- Store book titles.
- Maintain author information.
- Record publication dates.
- Record book registration details.
- View book information.

### 🔄 Book Issue and Return
- Issue books to customers.
- Record book issue details.
- Process book returns.
- Maintain issue and return dates.
- Track transaction status.

### 💳 Card Approval
- Card approval functionality.
- Customer card-related information management.

### 📊 Transaction Management
- Record book-related transactions.
- Maintain transaction history.
- Access transaction information.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Graphical User Interface (GUI) |
| MySQL | Database management |
| JDBC | Database connectivity |
| IntelliJ IDEA | Development environment |
| JCalendar | Date selection component |

## 🗂️ Project Structure

```text
Book_Store_Inventory_System/
│
├── src/
│   ├── Store/
│   │   ├── Admin.java
│   │   ├── BookDetails.java
│   │   ├── BookIssueReturn.java
│   │   ├── BookRegistration.java
│   │   ├── CardApprove.java
│   │   ├── Conn.java
│   │   ├── CustomerAdmin.java
│   │   ├── CustomerBookDetails.java
│   │   ├── CustomerDetails.java
│   │   ├── Pinchange.java
│   │   ├── SignUp1.java
│   │   ├── SignUp2.java
│   │   ├── TransAction.java
│   │   └── login.java
│   │
│   └── images/
│
├── .gitignore
└── Book_Store_Inventory_System.iml
```

## ⚙️ Requirements

Before running the application, make sure you have installed:

- Java Development Kit (JDK).
- IntelliJ IDEA or another Java IDE.
- MySQL Server.
- MySQL JDBC Driver.
- JCalendar library.

## 🚀 How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/AyeshKuruppu/Book_Store_Inventory_System.git
```

### 2. Open the Project

Open the cloned project using IntelliJ IDEA.

### 3. Configure MySQL Database

Create a MySQL database named:

```sql
CREATE DATABASE bookstore;
```

Configure the database connection in `Conn.java` according to your local MySQL username and password.

Make sure the required database tables are created before running the application.

### 4. Add Required Libraries

Add the following dependencies to the project:

- MySQL Connector/J
- JCalendar

### 5. Run the Application

Run the following Java class:

```text
Store.login
```

The application will launch the Book Store Management System login interface.

## 🧠 Concepts Covered

This project demonstrates practical knowledge of:

- Object-Oriented Programming (OOP).
- Java Classes and Objects.
- Inheritance.
- Event Handling.
- Java Swing Components.
- ActionListener Interface.
- Exception Handling.
- JDBC Database Connectivity.
- SQL Queries.
- CRUD Operations.
- User Authentication.
- GUI Application Development.

## 🔮 Future Improvements

- Implement secure password hashing.
- Improve database security using PreparedStatement.
- Add advanced inventory tracking.
- Implement book stock quantity management.
- Add sales and payment management.
- Generate sales and inventory reports.
- Improve the user interface.
- Implement role-based access control.

## 👨‍💻 Developer

**Ayesh Kuruppu**

B.Sc. in Information Technology Undergraduate  
Open University of Sri Lanka (OUSL)

**Interests:** Java Programming | Computer Networking | Database Management | Software Development

## 📂 GitHub Repository

[Book Store Management System – GitHub](https://github.com/AyeshKuruppu/Book_Store_Inventory_System)

---

⭐ If you find this project interesting, feel free to star the repository!

