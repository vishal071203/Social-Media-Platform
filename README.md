# 📱 Social Media Platform – Microservices Architecture (Month 3 Project)

A fully distributed **social media platform** built using **Spring Boot Microservices**,  
**React Frontend**, **API Gateway**, **Eureka Service Discovery**, **PostgreSQL**, and **Docker**.

This project demonstrates a production-style cloud-native application containing:

- 6+ Microservices  
- Centralized API Gateway  
- Distributed Tracking (Analytics)  
- Real-time Chat (WebSocket)  
- Media Upload Service  
- Notifications  
- JWT Authentication  
- Full React Frontend (Context API)  
- Docker Compose Orchestration  

---

# 🏗️ **Architecture Overview**

      ┌────────────────────────────────────────────────────┐
      │   Media Service (8085) • Chat Service (8084)       │
      │   Analytics Service (8086)                         │
      └────────────────────────────────────────────────────┘

                 ┌──────────────────────────────┐
                 │ Eureka Server (Service Disc.)│
                 │ 8761                         │
                 └──────────────────────────────┘

---

# ✨ **Features**

### User Management
- Registration  
- Login (JWT Authentication)  
- Password Encryption  

### Posts Service
- Create post  
- View all posts  
- View posts by user  

### Notifications Service
- Stores notifications  
- Fetch by user  

### Chat Service
- WebSocket real-time messaging  
- Chat history storage  

### Media Upload
- Upload files (image/video)  
- Local storage (`uploads/`)  
- Metadata saved to PostgreSQL  

### Analytics Tracking
- Stores user interactions  
- View by user or event type  

### Frontend
- React 18 + Context API  
- Login/Register UI  
- Post creation + listing  
- Upload media  
- Notifications view  
- Simple clean interface  

---

# 🗂️ **Microservices**

| Service | Port | Description |
|--------|------|-------------|
| **User Service** | 8081 | Authentication, Registration, JWT |
| **Post Service** | 8082 | CRUD for posts |
| **Notification Service** | 8083 | Stores notifications |
| **Chat Service** | 8084 | WebSocket chat |
| **Media Service** | 8085 | Media upload + metadata |
| **Analytics Service** | 8086 | Interaction tracking |
| **API Gateway** | 8080 | Central routing |
| **Eureka Server** | 8761 | Service discovery |

---

# 🌐 **API Gateway Routes**

| Route | Microservice |
|-------|--------------|
| `/api/users/**` | user-service |
| `/api/posts/**` | post-service |
| `/api/notifications/**` | notification-service |
| `/api/chat/**` | chat-service |
| `/api/media/**` | media-service |
| `/api/analytics/**` | analytics-service |

---

# 🛠️ **Technologies Used**

### Backend
- Spring Boot 2.7  
- Spring Web  
- Spring Data JPA  
- Spring Cloud Gateway  
- Spring Cloud Eureka  
- WebSocket  
- JWT (jjwt 0.9.1)  
- PostgreSQL  
- Docker  

### Frontend
- React 18  
- Context API  
- Axios  

### DevOps
- Docker Compose  
- Containerized microservices  

---

# 📦 **Project Structure**

