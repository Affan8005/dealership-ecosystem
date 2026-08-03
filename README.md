# 🚗 Car Dealership Ecosystem

> **Connected. Independent. Scalable.**

<p align="center">
  <img src="assets/architecture.png" alt="Car Dealership Ecosystem Architecture" width="900"/>
</p>

---

## 📖 About the Project

The **Car Dealership Ecosystem** is a backend project built using **Spring Boot** to simulate how different dealership modules can work independently while communicating with each other through REST APIs.

Instead of building one large application, the ecosystem is divided into separate services, each responsible for a specific business domain.

The goal of this project is not only to build CRUD operations, but also to understand how real backend systems are designed, organized, and connected.

---

# 🏗️ Current Architecture

```
                   🚗 Showroom
                        │
        REST APIs (WebClient + DTOs)
                        │
                        ▼
                 🔧 Spare Parts

            🚧 Servicing (Coming Soon)
```

Each application runs independently and exposes its own REST APIs.

Applications communicate only when necessary by exchanging DTOs instead of internal entities.

---

# 🚀 Current Applications

## 🚗 Showroom Application

Manages dealership vehicles.

### Features

- Add, Update and Delete Cars
- Search Cars by:
  - Name
  - Company
  - Category
  - Fuel Type
  - Drive Type
  - Warehouse Location
  - Price
  - Availability
  - Sunroof
  - Total Sold
- Global Exception Handling
- DTO Based Communication
- RESTful APIs

---

## 🔧 Spare Part Application

Responsible for managing dealership inventory.

### Features

- Add, Update and Delete Spare Parts
- Search by:
  - Part Name
  - Category
  - Manufacturer
  - Warehouse
  - Compatibility
  - Availability
- Inventory Management
- RESTful APIs

---

# 🔄 Communication

The Showroom application communicates with the Spare Part application using **Spring WebClient**.

Only the required information is transferred between applications using DTOs to keep services independent and loosely coupled.

Current communication flow:

```
Showroom
      │
      │ WebClient
      ▼
Spare Parts
```

---

# 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- WebClient
- Maven
- Git
- GitHub

---

# 📁 Project Structure

```
Dealership-Ecosystem
│
├── showroom-app
│
├── spare-part-app
│
├── servicing-app (In Progress)
│
├── assets
│   └── architecture.png
│
└── README.md
```

---

# 🎯 Roadmap

### Completed

- ✅ Showroom Application
- ✅ Spare Part Application
- ✅ RESTful APIs
- ✅ Global Exception Handling
- ✅ WebClient Integration
- ✅ DTO Communication
- ✅ GitHub Repository

### Currently Working On

- 🚧 Servicing Application

### Planned

- ⏳ Complete Dealership Ecosystem
- ⏳ Authentication & Authorization
- ⏳ Dashboard
- ⏳ Reporting
- ⏳ Better Documentation

---

# 💭 Why I Built This

I wanted to move beyond building standalone CRUD applications and understand how independent backend applications communicate in a real-world environment.

This project is helping me learn:

- Layered Architecture
- REST API Design
- Spring Boot Best Practices
- DTO Pattern
- Exception Handling
- Inter-Application Communication
- Git & GitHub Workflow

Every application in this repository has been built from scratch as part of my Spring Boot learning journey.

---

# 📌 Future Vision

The long-term goal is to build a complete dealership ecosystem where:

- 🚗 Showroom manages vehicles.
- 🔧 Spare Parts manages inventory.
- 🛠️ Servicing manages maintenance records.
- 📊 Dashboard provides analytics across all applications.

Each module will remain independent while communicating through REST APIs.

---

# 👨‍💻 Author

**Shaikh Affan**

GitHub: **https://github.com/Affan8005**

---

> *This project is actively being developed. New services and features will continue to be added as the ecosystem grows.*
