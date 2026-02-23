# 🔐 Spring Security JWT Authentication System

```{=html}
<p align="center">
```
`<img src="https://media.giphy.com/media/f3iwJFOVOwuy7K6FFw/giphy.gif" width="500"/>`{=html}
```{=html}
</p>
```
```{=html}
<p align="center">
```
`<b>`{=html}Secure • Scalable • Production Ready`</b>`{=html}
```{=html}
</p>
```
```{=html}
<p align="center">
```
`<img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java"/>`{=html}
`<img src="https://img.shields.io/badge/SpringBoot-3.x-brightgreen?style=for-the-badge&logo=springboot"/>`{=html}
`<img src="https://img.shields.io/badge/SpringSecurity-6.x-green?style=for-the-badge"/>`{=html}
`<img src="https://img.shields.io/badge/JWT-Authentication-blue?style=for-the-badge"/>`{=html}
`<img src="https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven"/>`{=html}
```{=html}
</p>
```

------------------------------------------------------------------------

## 🚀 About The Project

This project is a **secure authentication & authorization system** built
using **Spring Boot and Spring Security**.\
It implements **JWT-based authentication**, **role-based access
control**, and **stateless session management**.

Designed with production-level security practices.

------------------------------------------------------------------------

## ✨ Features

-   🔐 User Registration & Login\
-   🛡 Role-Based Authorization (USER / ADMIN)\
-   🔑 JWT Token Generation & Validation\
-   🔒 Password Encryption using BCrypt\
-   ⚡ Stateless Authentication\
-   🚫 CSRF Disabled for REST APIs\
-   🧱 Custom JWT Authentication Filter\
-   📦 RESTful API Architecture\
-   📊 Proper Exception Handling & Logging

------------------------------------------------------------------------

## 🏗️ Project Architecture

Client → Controller → Service → Repository → Database\
                ↓\
          JWT Filter → Security Context

------------------------------------------------------------------------

## 🛠 Tech Stack

  Technology        Description
  ----------------- --------------------------------
  Java 17+          Core Language
  Spring Boot       Backend Framework
  Spring Security   Authentication & Authorization
  JWT               Token-based Security
  Maven             Build Tool
  MySQL / H2        Database
  Lombok            Boilerplate Reduction

------------------------------------------------------------------------

## 🔄 Authentication Flow

1.  User registers with email & password.
2.  Password is encrypted using BCrypt.
3.  User logs in.
4.  Server generates JWT token.
5.  Client sends token in header: Authorization: Bearer `<token>`{=html}
6.  JWT Filter validates token for each request.
7.  Access granted based on roles.

------------------------------------------------------------------------

## ⚙️ Setup & Installation

### 1️⃣ Clone Repository

git clone https://github.com/your-username/Spring-Security.git\
cd Spring-Security

### 2️⃣ Configure application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/your_db\
spring.datasource.username=root\
spring.datasource.password=your_password\
jwt.secret=your_secret_key

### 3️⃣ Run Project

mvn spring-boot:run

Server runs on:\
http://localhost:8080

------------------------------------------------------------------------

## 🧪 API Endpoints

  Method   Endpoint             Description
  -------- -------------------- ---------------------
  POST     /api/auth/register   Register user
  POST     /api/auth/login      Login user
  GET      /api/user            USER role required
  GET      /api/admin           ADMIN role required

------------------------------------------------------------------------

## 🔮 Future Enhancements

-   🔁 Refresh Token Implementation\
-   🌐 OAuth2 (Google / GitHub Login)\
-   🚦 Rate Limiting\
-   🏢 API Gateway Integration\
-   🧪 Unit & Integration Testing

------------------------------------------------------------------------

## 👨‍💻 Author

**Devansh Mishra**\
Spring Boot & Backend Developer

------------------------------------------------------------------------

## ⭐ Support

If you like this project:

-   ⭐ Star the repository\
-   🍴 Fork it\
-   🤝 Contribute
