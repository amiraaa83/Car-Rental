# Car-Rental-Management-System

## Description
This application is a Car Rental Management System developed in **Java**, featuring a graphical user interface (GUI) for streamlining the management of vehicles and reservations. The project is built upon a Layered Architecture to ensure logical decoupling, code maintainability, and efficient testing.

The application supports CRUD (Create, Read, Update, Delete) operations for cars and their associated rentals. It features a robust data persistence strategy with support for multiple storage formats, including in-memory storage, text files, binary files, and relational databases.

## Technologies & Frameworks
* **Language:** Java 17
* **GUI / Frontend:** JavaFX, FormsFX
* **Database:** SQLite
* **Testing:** JUnit 5
* **Build Tool:** Maven

## Architecture & Design Patterns
The project strictly adheres to **SOLID** principles and leverages advanced Object-Oriented Programming (OOP) concepts:
* **Layered Architecture:**
  * **Domain:** Contains the data models (`Entity`, [Masina](cci:2://file:///c:/Users/david/Downloads/a4-amiraaa83-main/lab4_map2/src/main/java/org/example/lab4_map2/domain/Masina.java:2:0-51:1), [Inchiriere](cci:2://file:///c:/Users/david/Downloads/a4-amiraaa83-main/lab4_map2/src/main/java/org/example/lab4_map2/domain/Inchiriere.java:6:0-72:1)).
  * **Repository:** The data access layer.
  * **Service:** Encapsulates the core business logic.
  * **UI / Controllers:** The presentation layer (JavaFX Controllers) handling user interactions.
* **Generic Repository Pattern:** The persistence layer utilizes Java Generics (`IRepository<T>`) to promote code reusability across different entities. It includes abstracted implementations for `InMemoryRepository`, `TextFileRepository`, `BinaryFileRepository`, and `DbRepository` (for SQLite).
* **Dependency Injection & Singleton:** Used for injecting services (`EntityManage`, `RentManage`) into controllers, ensuring a centralized, single instance for state modification.
* **Separation of Concerns:** The visual components (FXML files) are completely decoupled from the interface logic (Java Controllers), resulting in highly modular and extensible code.
* **Custom Exceptions:** Domain-specific exceptions (e.g., `RepositoryException`, `DuplicateEntityException`) are actively used to ensure a stable and predictable application flow.

## Key Features
* **Fleet Management:** Management of cars (Add, View, Delete based on ID).
* **Rental Operations:** Linking a specific car to a designated time frame (Start Date and End Date).
* **Data Persistence:** Automatic data saving directly into a local SQLite database, preventing data loss between application sessions.
* **Input Validation:** Extensive validation for date formats and user inputs using dedicated utility classes.
* **Visual Feedback:** Interactive Alert Boxes to notify users about successful operations or validation errors.
