**Java SE - Vehicle Rental Management System ( Standalone Application )**

<img width="100" height="100" alt="Logo" src="https://github.com/user-attachments/assets/30090ef2-2950-4c93-bc5d-0f85bb3804d3" />

**Complete Vehicle Rental Solution Built with Java SE**

[![Java](https://img.shields.io/badge/Java-SE-orange?style=flat-square&logo=java)](https://www.java.com/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![JDBC](https://img.shields.io/badge/JDBC-Connected-green?style=flat-square)](https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc/)
[![JasperReports](https://img.shields.io/badge/JasperReports-6.x-red?style=flat-square)](https://community.jaspersoft.com/)

[Features](#features) · [Installation](#installation) · [Screenshots](#screenshots) · [Documentation](#documentation)

---

## 📋 Overview

**RideSwift** is a comprehensive vehicle rental management system developed using **Java SE** with **Object-Oriented Programming** principles. The application streamlines the entire rental process—from vehicle inventory management to customer bookings, payment processing, and automated receipt generation.

Built with a robust **MySQL** database backend and **JDBC** connectivity, RideSwift provides a reliable, desktop-based solution for vehicle rental businesses of all sizes.

### 🎯 Purpose

This system eliminates manual paperwork and streamlines rental operations by providing:
- Vehicle availability tracking
- Receipt generation
- Customer history and rental records
- Comprehensive reporting and analytics


🚙 Vehicle Management
👥 Customer Management
📅 Booking & Rental System
📊 Reports & Analytics
🔐 Security & Access Control


## 🛠️ Technology Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Java SE (JDK 8+) |
| **Programming Paradigm** | Object-Oriented Programming (OOP) |
| **Database** | MySQL 8.0 |
| **Database Connectivity** | JDBC (Java Database Connectivity) |
| **GUI Framework** | Java Swing / AWT |
| **Reporting** | JasperReports 6.x |
| **Build Tool** | Apache Maven / Gradle *(optional)* |
| **IDE** | NetBeans / IntelliJ IDEA |


## 🏗️ System Architecture

### Object-Oriented Design Principles Applied:
- **Encapsulation**: Data hiding with private fields and public methods
- **Inheritance**: Base classes for common entities (Person → Customer, Employee)
- **Polymorphism**: Method overriding for specialized behaviors
- **Abstraction**: Abstract classes and interfaces for flexible design

## 🚀 Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- MySQL Server 8.0+
- MySQL Workbench (optional, for database management)
- NetBeans/IntelliJ IDEA/Eclipse IDE

### Step 1: Clone the Repository
```bash
git clone https://github.com/DilshanX09/java-se-vehicle-rental-system-standalone-software
cd java-se-vehicle-rental-system-standalone-software
```

### Step 2: Database Setup
```bash
# Create database
mysql -u root -p

CREATE DATABASE rideswift_db;
USE rideswift_db;

# Import database schema
SOURCE docs/diagrams/rideswift_schema.sql;
```

### Step 3: Configure Database Connection
Edit `src/utils/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/rideswift_db";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

---

## 💡 Key Highlights

### OOP Implementation
✅ **Encapsulation** - Private data members with getters/setters
✅ **Inheritance** - Hierarchical class structure for code reuse
✅ **Polymorphism** - Method overloading and overriding
✅ **Abstraction** - Abstract classes and interfaces for flexibility

### JDBC Best Practices
✅ Connection pooling for better performance
✅ Proper resource management (try-with-resources)

### JasperReports Integration
✅ Custom report templates (.jrxml)
✅ Dynamic data binding from database
✅ PDF generation for invoices and receipts
✅ Professional formatting and branding

## 🤝 Contributing

Contributions are welcome! Please follow these steps:
1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: https://github.com/DilshanX09
- LinkedIn: https://www.linkedin.com/in/chamod-dilshan-a52172243/

### ⭐ Star this repository if you find it helpful!

Made with ❤️ and ☕ by Chamod Dilshan
