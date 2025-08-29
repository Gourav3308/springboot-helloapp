# 🌐 Spring Boot Hello App

A simple Spring Boot application demonstrating **REST API development** and **UI integration** with Thymeleaf + Bootstrap.  
This project was built as part of a **Technohacks Internship Task** and tested using both **Postman** and a **browser-based UI**.

---

## 🚀 Features
- ✅ REST API endpoint with query parameters  
- ✅ Postman testing support  
- ✅ Thymeleaf-based UI with Bootstrap styling  
- ✅ Dynamic user greeting (default = `World`)  

---

## 🛠 Tech Stack
- Java 17+  
- Spring Boot 3.x (Spring Web + Thymeleaf)  
- Maven  
- Postman (for API testing)  
- Bootstrap 5 (for frontend styling)  

mvn spring-boot:run


## ▶️ How to Run Locally

1. **Clone the repository**
   ```bash
   git clone https://github.com/Gourav3308/springboot-helloapp.git
   cd springboot-helloapp


Access the application

REST API: http://localhost:8080/api/hello?name=Technohacks
UI: http://localhost:8080/

🔍 API Testing with Postman
Endpoint:GET http://localhost:8080/api/hello

Parameters:
name (optional, default = "World")

GET http://localhost:8080/api/hello?name=Gourav
Response → "Hello, Gourav"


🎨 UI Demo

Home page / includes:
Input form to enter a name
Greeting message displayed dynamically
Bootstrap styling for modern look


📌 About

This mini-project was developed as part of the Technohacks Internship to demonstrate:
Basic REST API design
Postman testing workflow
UI integration with Thymeleaf templates

👨‍💻 Author: Gourav Kumar
🔗 GitHub: @Gourav3308
