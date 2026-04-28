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

## 🛡️ Data Validation & Error Handling

The system ensures only "clean" data is persisted. For example, emails must be valid and unique, and ages must be positive integers. 

### Standardized Error Format:
```json
{
  "path": "/api/v1/students/import",
  "status": 409,
  "message": "Email abraham@example.com already exists",
  "timestamp": "2026-04-28T13:39:13"
}
