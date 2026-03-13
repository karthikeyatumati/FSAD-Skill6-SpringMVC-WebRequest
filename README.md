# SKILL-6: Spring MVC Web Request Handling Demo

**Course:** 24SDCS02 - Full Stack Application Development  
**Department:** CSE / CS&IT / AI&DS

## Overview
Online Library System using Spring Boot MVC with `@RestController`.  
Demonstrates GET, POST, PathVariable, RequestParam, and JSON handling.

## Project Structure
```
FSAD-Skill6-SpringMVC/
├── src/main/java/com/library/
│   ├── LibraryApplication.java         ← @SpringBootApplication
│   ├── model/
│   │   └── Book.java                   ← Model class
│   └── controller/
│       └── LibraryController.java      ← @RestController
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## Run in STS
1. File → Import → Maven → Existing Maven Projects
2. Right-click project → Run As → Spring Boot App
3. Open browser: `http://localhost:8080`

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/welcome` | Welcome message |
| GET | `/count` | Total book count (int) |
| GET | `/price` | Sample book price (double) |
| GET | `/books` | List of book titles |
| GET | `/books/{id}` | Book details by ID |
| GET | `/search?title=CleanCode` | Search by title param |
| GET | `/author/{name}` | Books by author name |
| POST | `/addbook` | Add a book (JSON body) |
| GET | `/viewbooks` | View all added books |

## Sample POST Request (Postman / curl)
```json
POST http://localhost:8080/addbook
Content-Type: application/json

{
  "id": 10,
  "title": "Head First Java",
  "author": "Kathy Sierra",
  "price": 399.00
}
```

## GitHub Push Commands
```bash
git init
git add .
git commit -m "SKILL-6: Spring MVC Web Request Handling Demo"
git remote add origin https://github.com/yourusername/FSAD-Skill6-SpringMVC.git
git branch -M main
git push -u origin main
```
"# FSAD-Skill6-SpringMVC-WebRequest" 
