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


## 🔐 Authentication System

The system includes session-based authentication to protect subscriber management functions.


Features:

- User login validation
- Database-based credential verification
- Session management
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
Validate User Database
     |
     ▼
Create Session
     |
     ▼
Access Subscriber Portal
```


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

Stores authentication information.

```
id
username
password
role
```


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
- Environment variable configuration
- Secure credential management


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
