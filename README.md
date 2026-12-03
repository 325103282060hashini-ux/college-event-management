# 🎓 College Event Management System

## DevOps Case Study

This project demonstrates the implementation of a complete DevOps workflow for a **College Event Management System** using modern DevOps tools and practices.

---

## 📌 Project Overview

The College Event Management System is a Spring Boot application that helps manage college events efficiently. The project was containerized using Docker, integrated with Jenkins for Continuous Integration (CI), and deployed on Kubernetes.

---

## 🚀 Technologies Used

- Java 21
- Spring Boot
- Maven
- Git
- GitHub
- Jenkins
- Docker
- Kubernetes
- H2 Database
- Postman

---

## 📁 Repository Structure

```
college-event-management
│
└── college-event-management-backup
    ├── src
    ├── Dockerfile
    ├── pom.xml
    ├── deployment.yaml
    ├── service.yaml
    ├── .mvn
    ├── lib
    └── postman
```

---

## 🔄 DevOps Workflow

```
Developer
    │
    ▼
GitHub
    │
    ▼
Jenkins
    │
    ▼
Maven Build
    │
    ▼
Docker Image
    │
    ▼
Docker Container
    │
    ▼
Kubernetes Deployment
```

---

## 🐳 Docker Commands

```bash
docker build -t college-event-management .
docker images
docker run -d -p 8080:8080 college-event-management
docker ps
```

---

## ☸ Kubernetes Commands

```bash
kubectl apply -f deployment.yaml
kubectl apply -f service.yaml

kubectl get pods
kubectl get deployments
kubectl get services
```

---

## ✨ Features

- User Registration
- User Login
- Event Management
- REST APIs
- Docker Containerization
- Continuous Integration using Jenkins
- Kubernetes Deployment

---


## Live Website

🚀 Deployed Application:

https://college-event-management-gu7m.onrender.com


## 👨‍💻 Developed By

DevOps Case Study Team
        Team 1
