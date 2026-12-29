# 📡 World Comms Portal

## Subscriber Management System

A Java-based **telecommunications subscriber management platform** designed to simulate an enterprise telecom service management environment.

The system demonstrates the complete lifecycle of an enterprise web application — from client requests entering through a reverse proxy, application processing through a layered Java architecture, database transactions, and containerized deployment on a Linux server.

This project focuses on applying real-world software engineering practices including:

- MVC architecture
- Servlet-based backend development
- Service Layer pattern
- DAO design pattern
- REST API implementation
- Database integration
- Authentication and session management
- Docker container deployment
- Nginx reverse proxy configuration
- Linux server administration


---

# 🎯 Project Overview

Telecommunication companies require reliable systems to manage subscriber information, services, and account status efficiently.

The **World Comms Portal** provides an internal management platform where authenticated users can manage subscriber records through a web interface.

The system supports:

✅ User authentication  
✅ Role-Based Access Control (RBAC)  
✅ Multi-user authorization system  
✅ Subscriber CRUD operations  
✅ REST API endpoints  
✅ Layered backend architecture  
✅ MariaDB database integration  
✅ HTTPS reverse proxy access  
✅ Docker-based deployment  
✅ Linux server environment  


Instead of developing a simple standalone CRUD application, this project focuses on understanding how enterprise applications are structured, deployed, and maintained.


---

# 🏛️ System Architecture

The application follows a multi-layer architecture combined with containerized deployment.

```
                   Client Browser
                         |
                         |
                       HTTP
                         |
                         ▼
                Nginx Reverse Proxy
                         |
                         |
                         ▼
                  Apache Tomcat
              (Java Web Application)
                         |
                         |
                         ▼
              Servlet Controller Layer
                         |
                         |
                         ▼
              Subscriber Service Layer
                         |
                         |
                         ▼
                    DAO Layer
                         |
                         |
                         ▼
                  MariaDB Database
```


Docker deployment architecture:

```
                Docker Network

                      |
                      |

        +----------------------------+
        |                            |
        ▼                            ▼

   Nginx Container           Tomcat Container
   Port 80                   Port 8080
        |                            |
        |                            |
        +------------+---------------+
                     |
                     ▼

             MariaDB Container
             Port 3306
```


---

# 🔄 Request Flow

Example: Viewing subscriber records


```
User accesses portal
        |
        ▼
Nginx receives request
        |
        ▼
Request forwarded to Tomcat
        |
        ▼
SubscriberServlet processes request
        |
        ▼
SubscriberService handles business logic
        |
        ▼
SubscriberDAO executes SQL query
        |
        ▼
MariaDB returns data
        |
        ▼
JSP renders webpage
```


This separation improves maintainability by keeping presentation, business logic, and database operations independent.


---

# ✨ Features


## 🔐 Authentication & Authorization System

The system implements a security layer combining:

```
Authentication + Authorization + Role-Based Access Control (RBAC)
```

Authentication answers:
> "Who are you?"

Authorization answers:
> "What are you allowed to do?"

The authentication system provides:
- User login validation
- Database-based credential verification
- Session management
- Protected pages using Servlet Filter
- User identity tracking
- Role information storage

Authentication flow:

```
Login Page
    |
    ▼
LoginServlet
    |
    ▼
Validate User Database
    |
    ▼
Create User Session
    |
    ▼  
Store User Identity
    |
    ▼
Access Portal
```

The user session stores:
```
userId
username
fullName
role
```

Example:
```
User ID:
1

Username:
admin

Full Name:
System Administrator

Role:
ADMIN
```

---

# 👥 Role-Based Access Control (RBAC)


The system implements role-based authorization to control user permissions.

User roles:

| Role | Access Level |
|------|--------------|
| ADMIN | Full system access |
| STAFF | Operational management access |
| VIEWER | Read-only access |

Example:

```
ADMIN
|
+-- Manage users
+-- Manage subscribers
+-- Access all features

STAFF
|
+-- Manage subscriber operations

VIEWER
|
+-- View subscriber information only
```

Authorization flow:
```
Request
   |
AuthFilter
(Is user logged in?)
   |
AuthorizationFilter
(Is role allowed?)
   |
Servlet
   |
Service Layer
   |
DAO Layer
   |
Database
```

Role definitions are centralized using:
```
security/Role.java
```

Example:
```java
Role.ADMIN
Role.STAFF
Role.VIEWER
```

This prevents duplicated role strings and improves maintainability.

---

# 👥 Subscriber Management System

Users can perform complete subscriber management operations.


## Create

Add new subscriber records.

## Read

View subscriber information.

## Update

Modify subscriber details.

## Delete

Remove subscriber records.


Subscriber information managed:

- Subscriber ID
- Subscriber Name
- Service Type
- Account Status


---

# 🌐 REST API Module

The project includes REST-style API endpoints for subscriber operations.

API flow:

```
Client
  |
  ▼
JSON Request
  |
  ▼
SubscriberApiServlet
  |
  ▼
Service Layer
  |
  ▼
DAO Layer
  |
  ▼
MariaDB
```


Example endpoint:

```
GET /telecom/api/subscribers
```

The API returns subscriber information in JSON format.


---

# 🧱 Application Architecture


The backend follows a layered architecture:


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


## Controller Layer

Responsible for:

- Receiving HTTP requests
- Processing user input
- Calling service functions
- Returning responses


Examples:

```
LoginServlet.java
SubscriberServlet.java
AddSubscriberServlet.java
UpdateSubscriberServlet.java
DeleteSubscriberServlet.java
SubscriberApiServlet.java
```


---

## Service Layer

Responsible for:

- Business logic
- Application rules
- Coordinating operations between controllers and database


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


---

## DAO Layer

Responsible for:

- SQL execution
- Database communication
- Mapping database records into Java objects


Example:

```
SubscriberDAO

      |
      ▼

MariaDB
```


---

# 🗄️ Database Design


Database:

```
MariaDB
```


Main tables:


## subscriber

Stores subscriber information.

```
id
name
service
status
```


## users

Stores user authentication and authorization information.

```
id
username
password
full_name
role
```

Example users:

| Username | Role |
|------|--------------|
| admin | ADMIN |
| staff | STAFF |
| viewer | VIEWER |

The role column determines the permissions available to each user.

---

# 📝 Audit Logging Foundation

The project introduces an audit logging foundation for tracking system activities.

Components:
```
audit/
├── AuditDAO.java
└── AuditService.java
```

Purpose:
- Record important system activities
- Improve traceability
- Support future security monitoring features

---

# 🖥️ Deployment Environment


The application is deployed using Docker containers on an AlmaLinux virtual machine.


Deployment environment:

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
Docker Engine
      |
      |
      +----------------+
      |                |
      ▼                ▼

   Nginx            Tomcat
                      |
                      ▼
                 Java WAR

                      |
                      ▼

                  MariaDB
```


---

# 🌐 Reverse Proxy Configuration


Nginx acts as the external entry point.

User access:

```
http://server-ip
```


Request flow:

```
Browser

   |
   ▼

Nginx Container
(Port 80)

   |
   ▼

Tomcat Container
(Port 8080)

   |
   ▼

Java Application
```


Responsibilities:


| Component | Responsibility |
|-|-|
| Nginx | Reverse proxy and HTTP routing |
| Tomcat | Java application server |
| Servlet | Request processing |
| MariaDB | Data persistence |


---

# 🐳 Docker Deployment


The project uses Docker Compose to manage multiple services.


Services:


## Nginx Container

Purpose:

- External web entry point
- Reverse proxy routing


## Tomcat Container

Purpose:

- Runs Java WAR application


## MariaDB Container

Purpose:

- Stores application data


Deployment command:

```bash
docker compose up -d
```


Check containers:

```bash
docker ps
```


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


## Web Server

- Nginx


## Container Platform

- Docker
- Docker Compose


## Operating System

- AlmaLinux


## Development Tools

- VS Code
- Linux Terminal
- Git
- GitHub


---

# 📂 Project Structure


```
telecom-project/

│
├── telecom/
│
│   ├── src/main/java/com/telecom/
│   │
│   │   ├── Servlet Layer
│   │   │
│   │   ├── Service Layer
│   │   │
│   │   ├── DAO Layer
│   │   │
│   │   ├── Model
│   │   │
│   │   └── API
|   |   |
│   │   └── Security
|   |   |
│   │   └── Audit
│   │
│   ├── src/main/webapp/
│   │
│   ├── Dockerfile
│   │
│   └── pom.xml
│
│
└── docker-deployment/
    
    ├── docker-compose.yml
    │
    ├── database/
    │   └── init.sql
    │
    └── nginx/
        └── nginx.conf
```


---

# 🚀 Build and Deployment


## Build Application


Inside telecom directory:

```bash
mvn clean package
```


Generated file:

```
target/telecom.war
```


---

## Build Docker Image


```bash
docker build -t telecom-app .
```


---

## Start Full System


Inside docker-deployment:


```bash
docker compose up -d
```


Check services:

```bash
docker ps
```


---

# 📚 Engineering Concepts Learned


This project provided practical experience with:


### Software Development

- Java web application development
- MVC architecture
- Servlet programming
- JSP rendering
- REST API development


### Backend Engineering

- Service Layer architecture
- DAO pattern
- JDBC database operations
- Database schema design


### DevOps & Infrastructure

- Linux server management
- Docker containerization
- Docker Compose networking
- Nginx reverse proxy
- Application deployment


### Security

- Session authentication
- Secure credential management
- Role-Based Access Control (RBAC)
- User role management
- Authorization middleware design


---


# 👩‍💻 Author


**Ainaa Arissa**

Computer Science Undergraduate


Interested in:

- Software Engineering
- Backend Development
- Cloud Infrastructure
- Enterprise Application Development
- System Deployment
