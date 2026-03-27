Alpha Recon Full Stack Assessment

# Overview

This is a full-stack CRUD application built as part of the Alpha Recon assessment. The application allows users to create, view, update, and delete records with an optional note field.

The main focus of this project is simplicity, clean structure, and maintainability rather than adding unnecessary complexity.

---

# Tech Stack

Backend:

* Java 25
* Spring Boot
* Spring Data JPA
* H2 Database

Frontend:

* Angular
* TypeScript
* HTML/CSS

---

# Features

* Create user
* View users in table
* Update user
* Delete user
* Optional note field

Validation:

* First/Last name minimum 3 characters
* Email must be @gmail.com

---

# Project Structure

alpharecon-assessment/
backend/
assessment-ui/
README.md

---

# Setup Instructions

Prerequisites:

* Java 25
* Maven
* Node.js
* Angular CLI

---

Run Backend:

cd backend
mvn spring-boot:run

Runs on:
http://localhost:8080

---

Run Frontend:

cd assessment-ui
npm install
ng serve

Runs on:
http://localhost:4200

---

Database Access:

URL:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:alpharecondb

User:
sa

Password:
(leave blank)

---

# API Endpoints

GET    /api/users
POST   /api/users
PUT    /api/users/{id}
DELETE /api/users/{id}

---

# Design Decisions

* Used H2 for easy local setup with no external database required
* Used layered backend architecture for clean separation
* Used Angular standalone components for simplicity
* Focused on clean CRUD functionality

---

# Limitations

* Data is not persistent (resets on restart)
* No authentication
* Basic UI styling

---

# Summary

This project demonstrates a clean and simple full-stack CRUD application with proper structure and validation.
