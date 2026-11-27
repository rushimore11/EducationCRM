# 🎓 AI-Integrated Online Course Management System

### 🚀 Transforming E-Learning with AI, Automation, and Seamless Payments

This project is an **AI-powered online course management system** designed to simplify student learning, employee course publishing, and admin monitoring — all built using the **Spring Boot ecosystem** with **integrated Razorpay payment gateway** and **AI chatbot support**.

---

## 🧩 Tech Stack

| Layer | Technology Used |
|:------|:----------------|
| **Backend Framework** | Spring Boot |
| **ORM & Data Access** | Spring Data JPA |
| **Database** | MySQL |
| **Payment Integration** | Razorpay API |
| **AI Integration** | Custom AI Chatbot |
| **Build Tool** | Maven |
| **Server** | Tomcat (Embedded) |

---

## 🏗️ System Architecture

The system follows a **modular three-tier architecture**:

1. **Presentation Layer** – REST APIs for UI or client applications  
2. **Business Layer** – Handles course, payment, and chatbot logic  
3. **Persistence Layer** – Uses Spring Data JPA for ORM-based database operations  

---

## 🧠 Core Features

### 👨‍🎓 Student Module
- Browse and enroll in courses
- Secure payments via Razorpay
- AI chatbot for instant academic or course-related queries
- Maintain course progress and learning history

### 👩‍💼 Employee Module
- Upload and manage course content
- Track sales and student feedback
- Access AI-driven insights to optimize course performance

### 🧑‍💻 Admin Module
- Monitor user activities and transactions
- Manage employees and course catalog
- Dashboard with AI-based analytics for business insights

---

## 🤖 AI Integration

The system integrates an **AI Chatbot** that:
- Responds to student queries in real-time  
- Suggests relevant courses and learning paths  
- Helps employees/admins with predictive insights for content performance  

---

## 💳 Payment Gateway Integration

Integrated with **Razorpay API** to enable:
- Secure course purchases  
- Transaction logging and audit trail  
- Automatic invoice generation  

---

## ⚙️ Installation & Setup

```bash
# Clone this repository
git clone https://github.com/<your-username>/AI-Integrated-Course-Management-System.git

# Navigate into project directory
cd AI-Integrated-Course-Management-System

# Open in IDE (IntelliJ/Eclipse)
# Configure application.properties with your MySQL credentials

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
