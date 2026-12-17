# 📡 World Comms Portal  
## Subscriber Management System

[![Architecture diagram](https://gitdiagram.com/diagram-badge.svg)](https://gitdiagram.com/gunforawhile/telecom-sub-mgm-system?utm_source=readme&utm_medium=badge)

A Java-based **telecommunications subscriber management platform** built to simulate an enterprise telecom service environment.

This project demonstrates the complete lifecycle of a web application — from receiving HTTPS requests through a reverse proxy, processing business logic in a layered Java architecture, managing database transactions, and deploying the application on a Linux server.

The system is designed around enterprise development practices including:

- MVC-based application structure
- Service Layer architecture
- DAO design pattern
- JDBC connection pooling
- Session-based authentication
- Linux server deployment

---

# 🎯 Project Overview

Telecommunication providers require reliable systems to manage subscriber information efficiently.

The **World Comms Portal** provides an internal management platform where authenticated users can maintain subscriber records through a web interface.

The application supports:

✅ User authentication  
✅ Subscriber record management  
✅ CRUD operations  
✅ Layered backend architecture  
✅ Database integration  
✅ Secure HTTPS access  
✅ Linux-based deployment environment  

Instead of building a standalone CRUD application, this project focuses on understanding how real enterprise systems are structured and deployed.

---

# 🏛️ System Architecture

The application follows a multi-layer architecture where each component has a dedicated responsibility.

```
                   Client Browser
                         |
                         |
                       HTTPS
                         |
                         ▼
                Nginx Reverse Proxy
                 (SSL Termination)
                         |
                         |
                         ▼
                    Apache Tomcat
                         |
                         |
                         ▼
              Servlet Controller Layer
                         |
                         |
                         ▼
              Subscriber Service Layer
              (Business Logic)
                         |
                         |
                         ▼
                    DAO Layer
              (Database Operations)
                         |
                         |
                         ▼
            Tomcat JDBC Connection Pool
                         |
                         |
                         ▼
                      MariaDB
```

---

# 🔄 Request Flow Example

When a user views subscriber information:

```
User accesses portal
        |
        ▼
Nginx receives HTTPS request
        |
        ▼
Request forwarded to Tomcat
        |
        ▼
Servlet processes request
        |
        ▼
Service layer handles application logic
        |
        ▼
DAO executes SQL query
        |
        ▼
MariaDB returns subscriber data
        |
        ▼
JSP renders webpage
```

This structure separates responsibilities and improves maintainability.

---

# ✨ Features

## 🔐 Authentication System

The system includes a login mechanism to protect subscriber management functions.

Features:

- User login validation
- Session-based authentication
- Protected pages using Servlet Filter
- Automatic redirection for unauthenticated users

Authentication flow:

```
Login Page
     |
     ▼
LoginServlet
     |
     ▼
Database Verification
     |
     ▼
Create User Session
     |
     ▼
Access Subscriber Portal
```

---

# 👥 Subscriber Management

Users can manage subscriber information through a complete CRUD workflow.

## Create
Add new subscriber records.

## Read
View existing subscriber information.

## Update
Modify subscriber details.

## Delete
Remove subscriber records.

Managed information:

- Subscriber ID
- Subscriber Name
- Service Type
- Account Status

---

# 🧱 Application Design

The project uses a layered architecture:

```
Servlet Layer
      |
      ▼
Service Layer
      |
      ▼
DAO Layer
      |
      ▼
Database
```

---

## Controller Layer (Servlet)

Responsible for:

- Receiving HTTP requests
- Processing user input
- Calling service methods
- Forwarding results to JSP pages

Examples:

```
LoginServlet.java
SubscriberServlet.java
AddSubscriberServlet.java
UpdateSubscriberServlet.java
DeleteSubscriberServlet.java
```

---

## Service Layer

Responsible for:

- Business logic
- Data validation
- Coordinating application operations

Example:

```
SubscriberServlet
        |
        ▼
SubscriberService
        |
        ▼
SubscriberDAO
```

Keeping business rules inside the service layer prevents duplicated logic across controllers.

---

## DAO Layer

Responsible for:

- SQL execution
- Database communication
- Converting database records into Java objects

Example:

```
  SubscriberDAO
        |
        ▼
     MariaDB
```

---

# 🗄️ Database Connection Pooling

The application uses **Tomcat JDBC Connection Pool** for database connectivity.

Instead of creating a new database connection for every request:

### Without Connection Pooling

```
Request
  |
Create Connection
  |
Execute SQL
  |
Close Connection
```

### With Connection Pooling

```
Request
  |
Borrow Existing Connection
  |
Execute SQL
  |
Return Connection
```

Benefits:

- Reduced connection overhead
- Improved resource management
- Better scalability for multiple requests

---

# 🖥️ Deployment Environment

The application is deployed on an AlmaLinux virtual machine.

Deployment architecture:

```
Windows Host
      |
      ▼
VirtualBox
      |
      ▼
AlmaLinux Server
      |
      ▼
    Nginx
      |
      ▼
Apache Tomcat
      |
      ▼
telecom.war
      |
      ▼
   MariaDB
```

---

# 🌐 Reverse Proxy Configuration

Nginx acts as the external entry point.

User access:

```
https://company.local
```

Request flow:

```
Browser
   |
   ▼
Nginx :443
   |
   ▼
Tomcat :8080
   |
   ▼
Java Web Application
```

Responsibilities:

| Component | Role |
|-|-|
| Nginx | HTTPS handling and reverse proxy |
| Tomcat | Java application server |
| Java Servlet | Request processing |
| MariaDB | Data storage |

---

# 🛠️ Technology Stack

## Backend

- Java
- Jakarta Servlet API
- JSP
- Maven

## Application Server

- Apache Tomcat 10

## Database

- MariaDB
- JDBC
- Tomcat JDBC Connection Pool

## Web Server

- Nginx
- HTTPS / SSL

## Operating System

- AlmaLinux

## Development Tools

- VS Code
- Linux Terminal
- Git & GitHub

---

# 📂 Project Structure

```
telecom/
│
├── src/main/java/com/telecom/
│
│   ├── Servlet Layer
│   │   ├── LoginServlet.java
│   │   ├── SubscriberServlet.java
│   │   ├── AddSubscriberServlet.java
│   │   ├── EditSubscriberServlet.java
│   │   ├── UpdateSubscriberServlet.java
│   │   └── DeleteSubscriberServlet.java
│   │
│   ├── Service Layer
│   │   └── SubscriberService.java
│   │
│   ├── DAO Layer
│   │   └── SubscriberDAO.java
│   │
│   ├── Model
│   │   └── Subscriber.java
│   │
│   └── Security
│       └── AuthFilter.java
│
├── src/main/webapp/
│
│   ├── login.jsp
│   ├── subscribers.jsp
│   ├── addSubscriber.jsp
│   └── editSubscriber.jsp
|   └── index.jsp
|   └── style.css
│
└── pom.xml
```

---

# 🚀 Build & Deployment

## Build Application

```bash
mvn clean package
```

Generates:

```
target/telecom.war
```

---

## Deploy WAR File

Copy application:

```bash
sudo cp target/telecom.war /opt/tomcat/webapps/
```

Restart Tomcat:

```bash
sudo systemctl restart tomcat
```

---

## View Logs

```bash
sudo tail -f /opt/tomcat/logs/catalina.out
```

---

# 👩‍💻 Author

**Ainaa Arissa**

Computer Science Undergraduate

Interested in:
- Software Engineering
- Backend Development
- Cloud Infrastructure
- System Deployment
