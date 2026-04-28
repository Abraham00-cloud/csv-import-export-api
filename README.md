# Student Management System - CSV Import/Export API

This is a robust, production-ready REST API built with **Spring Boot** to manage student records through bulk CSV operations. This project demonstrates best practices in data validation, multi-layered architecture, and graceful error handling.

### Technical Assessment: Digicore Limited
This project serves as the technical submission for the **Junior Java Backend Engineer** role at **Digicore Limited**. It addresses the requirements for a scalable, reliable student management system with a focus on data integrity and professional error reporting.

---

## 🚀 Key Features

* **Bulk CSV Processing:** Efficiently parses and streams CSV data using Apache Commons CSV.
* **Intelligent Feedback:** Returns an `ImportSummaryDto` detailing exactly which rows succeeded and which failed (including row numbers and specific reasons).
* **Global Exception Handling:** Uses `@RestControllerAdvice` to ensure standardized JSON error responses.
* **Data Integrity:** Implements multi-layer validation (Jakarta Bean Validation + Database Unique Constraints).
* **Auto-Generated Documentation:** Fully integrated Swagger/OpenAPI UI for real-time API testing.
* **Efficient Retrieval:** Supports Spring Data Pagination and Sorting for high-performance data listing.

---

## 🛠 Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 17 |
| **Framework** | Spring Boot 3.x |
| **Database** | H2 (In-Memory) |
| **Mapping** | MapStruct (High-performance, type-safe bean mapping) |
| **CSV Library** | Apache Commons CSV |
| **Utility** | Lombok |
| **API Docs** | SpringDoc OpenAPI (Swagger UI) |

---

## 📡 API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/students/import` | Upload a `.csv` file for bulk import |
| `GET` | `/api/v1/students/export` | Download all records as a `.csv` file |
| `GET` | `/api/v1/students` | Get a paginated list of students |
| `GET` | `/api/v1/students/{id}` | Retrieve a specific student by ID |


---

## 🛠️ Build and Run

To get the application up and running locally, follow these steps:

1. **Build the project:**
   Use the Maven wrapper to clean and build the application:
   ```bash
   mvn clean install

---

## 🔍 Explore the API

Once the application is successfully running, you can interact with the endpoints and view the documentation directly through the integrated Swagger UI.

### 📖 Interactive Documentation
* **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
  
The Swagger interface allows you to:
* **Test Endpoints:** Execute `GET`, `POST`, and `DELETE` requests in real-time.
* **CSV Import:** Upload your `.csv` files directly to test the bulk import functionality.
* **Schema Inspection:** View the `ImportSummaryDto` and `StudentResponseDto` models.

### 🗄️ Database Console
* **H2 Console:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  * **JDBC URL:** `jdbc:h2:mem:studentdb`
  * **User Name:** `user`
  * **Password:** `pinpasser123`
```json


