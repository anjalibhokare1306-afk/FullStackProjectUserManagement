# Full Stack User Management System

A modern Full Stack User Management Application built using **Spring Boot**, **React.js**, **MySQL**, and **Docker**. This project demonstrates complete CRUD (Create, Read, Update, Delete) operations with a responsive frontend, RESTful backend APIs, database integration, and containerized deployment.

## 🚀 Features

* Add New Users
* View All Users
* Update Existing Users
* Delete Users
* User Details Page
* RESTful API Integration
* Responsive User Interface
* MySQL Database Connectivity
* Dockerized Application Deployment
* Spring Boot Backend Architecture
* React Frontend with Routing
* Bootstrap-based UI Design

---

## 🛠️ Tech Stack

### Frontend

* React.js
* React Router DOM
* Axios
* Bootstrap

### Backend

* Spring Boot
* Spring Data JPA
* Hibernate
* Maven

### Database

* MySQL

### DevOps

* Docker
* Docker Compose

---

## 📂 Project Structure

```text
FullStackProjectUserManagement
│
├── user-frontend/          # React Frontend
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── Dockerfile
│
├── UserManagement/         # Spring Boot Backend
│   ├── src/
│   ├── pom.xml
│   └── Dockerfile
│
├── docker-compose.yml
└── README.md
```

---

## ⚙️ Installation & Setup

### Clone Repository

```bash
git clone https://github.com/your-username/FullStackProjectUserManagement.git
cd FullStackProjectUserManagement
```

### Backend Setup

```bash
cd UserManagement
mvn clean install
mvn spring-boot:run
```

Backend runs on:

```text
http://localhost:8082
```

---

### Frontend Setup

```bash
cd user-frontend
npm install
npm start
```

Frontend runs on:

```text
http://localhost:3000
```

---

## 🗄️ MySQL Configuration

Update your database credentials in:

```properties
application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sitdb
spring.datasource.username=root
spring.datasource.password=Anjalib@1306
spring.jpa.hibernate.ddl-auto=update
```

---

## 🐳 Docker Deployment

Build and start containers:

```bash
docker-compose up --build
```

Run in detached mode:

```bash
docker-compose up -d
```

Stop containers:

```bash
docker-compose down
```

---

## 📡 API Endpoints

| Method | Endpoint   | Description    |
| ------ | ---------- | -------------- |
| GET    | /users     | Get All Users  |
| GET    | /user/{id} | Get User By ID |
| POST   | /user      | Create User    |
| PUT    | /user/{id} | Update User    |
| DELETE | /user/{id} | Delete User    |

---

## 📸 Application Workflow

1. User accesses React Frontend.
2. Frontend communicates with Spring Boot REST APIs.
3. Spring Boot processes requests.
4. Data is stored/retrieved from MySQL.
5. Response is sent back to the frontend.
6. Docker containers manage deployment and scalability.

---

## 🎯 Learning Outcomes

* Full Stack Development
* REST API Design
* React Component Architecture
* Database Integration
* Spring Boot Development
* Docker Containerization
* CRUD Operations
* MVC Architecture

---



## 👩‍💻 Author

**Anjali Bhokare**

Built as a Full Stack Development project using Spring Boot, React, MySQL, and Docker to demonstrate modern web application development practices.

