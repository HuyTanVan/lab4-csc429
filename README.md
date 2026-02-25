# lab4‑csc429

## Overview
This is a simple RESTful API built with **Spring Boot** for Lab 4 (CSC429).  
It provides two endpoints:
- `/` → home with basic info and links to other endpoints
- `/greeting` → returns a greeting message

## Base URL
http://localhost:8080/

## Endpoints

### GET `/`
Returns a welcome message and links to available endpoints.

**Response (JSON):**
```json
{
  "message": "Welcome to RestApi",
  "status": "SUCCESS",
  "home": "http://localhost:8080/",
  "greeting": "http://localhost:8080/greeting?name=YourName"
}
