# 🌟 iResearch

iRsearch is a backend platform built with **Spring Boot** that provides a dedicated space for **researchers** in Computer Science, such as HCI, AI, and Computer Graphics to exchange ideas and discuss research.
It comes with **JWT-based dual-token authentication**, **role-based access control (RBAC)**, **Redis-powered caching and session management**, **Kafka event streaming**, and **Elasticsearch-backed search** to keep discussions fast and organized.

---

## 🚀 Features

- 🔑 **Authentication & Email Verification**
- 🔐 **RBAC Permission System**
- ⚡ **Redis Cache & Session Control**
- 📩 **Notification & WebSocket Chat**
- 🔎 **Elasticsearch Post Search**
- 📊 **User Stats & Title System**
- 🪝 **Kafka Event Bus**
- 🧩 **Modular Architecture**

---


## 🛠 Quick Start

### 🔑 Prerequisites
- **JDK 17+** — required to run the backend locally
- **Maven 3.9+** — for building and running the Spring Boot project
- **Docker Desktop 4.30+** (Windows/macOS; includes Docker Engine & Compose v2)

---

### 📦 Backend Setup

1. Clone 仓库：
   ```bash
   git clone https://github.com/yourname/myforum-backend.git
   cd myforum-backend/deploy

### ⚙️ Configuration
1. **Start infrastructure services**

    - Make sure **Docker Desktop** (or **Docker Engine** on Linux) is running.
    - Use the included `docker-compose.yml` in the `deploy/` folder to start the external services (**MySQL**, **Redis**, **Kafka**, **Elasticsearch**):

    ```bash
      cd ./deploy
      docker compose up -d
      ```

2. **Configure application.yml**

   Edit `src/main/resources/application-example.yml` to set your configuration

   - **Configure Email Verification**

       Edit `src/main/resources/application-example.yml` to add your SMTP settings if you want to enable email-based account activation or password reset:

   ```yaml
   spring:
     mail:
       host: smtp.example.com
       username: you@example.com
       password: your-app-password
       port: 465/587
   ```
   - **Configure JWT secret key**

    The backend uses a **JWT secret key** to sign and verify tokens.  
    You can set it in `application.yml` or override it with an environment variable `JWT_SECRET`.

   ```yaml
   jwt:
    secretKey: ${JWT_SECRET:your_jwt_secret_here}      # 🔐 replace with a strong random secret for production
   ```


3. **Run the backend**

    - Build and start the Spring Boot application locally:

    ```bash
      mvn spring-boot:run
      # or
      mvn -DskipTests package
      java -jar target/<your-app>.jar
    ```
4. **Access the service**

    - The backend API runs at **http://localhost:8080** by default.
    - Open the interactive API documentation via **Swagger UI** at:  
      👉 **http://localhost:8080/swagger-ui/index.html**
    - Use Swagger UI to explore and test all available endpoints directly in the browser.
## 📂 Project Structure

```text
    src
    └── main
        ├── java/com/lychee
        │   ├── config         → Kafka / Redis / Security configuration
        │   ├── controller     → REST API controllers
        │   ├── service        → Core business logic && Data access services
        │   ├── mapper         → MyBatis-Plus mappers
        │   ├── pojo
        │   │   ├── entity     → Persistent entity classes mapped to database tables
        │   │   ├── dto        → Data Transfer Objects for incoming API requests
        │   │   └── vo         → View Objects for API responses
        │   ├── event          → Kafka producers & consumers
        │   ├── netty          → WebSocket communication
        │   └── util / security→ Utilities & security context
        └── resources
            ├── application.yml
   ```

## 🧩 Core Business Modules

| Module        | Description (EN)         |
|---------------|-------------------------|
| `auth`        | Auth & Email Activation  | 
| `user`        | Profile & Level System   |
| `post`        | Post Management          |
| `comment`     | Nested Comments          |
| `like`        | Like System              |
| `notification`| System Notifications     |
| `chat`        | WebSocket Private Chat   |
| `search`      | ES-based Search          |
| `statistic`   | User Statistics          |

## 🔐 Authentication & RBAC

- **Access Token + Refresh Token** mechanism
- **Redis** stores session state and limits concurrent logins
- `@PreAuthorize` for method-level permission checks
- Frontend supports **dynamic menu/button rendering** based on permissions

### 🔁 Login Flow

```text
[ User ] ⇄ [ Login API ]
          ⇩ Access + Refresh Tokens
       [ Frontend Stores Tokens ]
             ⇅
    [ API with Access Token ] ──▶ [ Spring Security ]
                                └─▶ Validate JWT + Redis
                                    ↳ Allow / Deny
             ⇵
     [ Refresh Token API ] ──▶ Refresh if access expired
```
## 🛠 Tech Stack

| Layer       | Stack                           |
|-------------|---------------------------------|
| Backend     | Spring Boot, MyBatis-Plus       |
| Realtime    | Netty WebSocket                 |
| Messaging   | Apache Kafka                    |
| Cache       | Redis                            |
| Database    | MySQL 8                          |
| Search      | Elasticsearch                    |
| Auth        | JWT + Spring Security + Redis    |
| Deployment  | Docker + Docker Compose          |

## 🧪 Tests

```text
src/test/java/com/myforum
├── controller             → Unit tests for controllers
├── service                → Unit tests for services and DAO layer
└── ApplicationTests.java  → Integration test for application startup
```
- run tests:
```console
$ mvn test
