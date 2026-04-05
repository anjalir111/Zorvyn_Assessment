# 💰 Finance Data Processing & Access Control

## 🚀 Overview
This is a robust Spring Boot backend system designed for managing financial records, enforcing role-based access control (RBAC), and serving dashboard analytics. 

Built with an emphasis on **clean architecture, database-level optimization, and stateless security**, this project serves as a comprehensive solution for a multi-role finance management platform.

---

## 🏗️ Key Architectural Decisions

To ensure scalability and maintainability, several deliberate engineering choices were made:

1. **Database-Level Aggregations:** Instead of loading records into application memory to calculate dashboard summaries, calculations (Sums, Groupings) are offloaded to PostgreSQL using JPQL. This prevents `OutOfMemoryErrors` as transaction volumes scale.
2. **Stateless JWT Security:** Authentication is completely stateless. User roles are embedded directly into the JWT claims, allowing the application to authorize requests securely without requiring repeated database lookups for every API call.
3. **Centralized Error Handling:** A `@RestControllerAdvice` intercepts all exceptions, transforming validation failures and business logic errors into clean, standardized JSON responses with correct HTTP status codes (e.g., 400 Bad Request, 404 Not Found, 403 Forbidden).
4. **Pagination & Sorting:** Built-in `Pageable` support prevents overloading the client when querying large datasets of financial records.

---

## 🛠 Tech Stack
* **Core:** Java 17, Spring Boot 3
* **Data Access:** Spring Data JPA, Hibernate
* **Database:** PostgreSQL (Neon)
* **Security:** Spring Security, JWT (io.jsonwebtoken)
* **Validation:** Spring Boot Starter Validation

---

## 🔐 Security & Authentication (Mock Setup)

Per the assignment guidelines, a simplified **Mock Authentication** flow is implemented. There are no passwords. 

**Login Flow:**
1. Send a POST request to `/auth/login?email=admin@backend.com` (Assuming this email exists in your DB).
2. The system verifies the user exists and is active.
3. A JWT is generated containing the user's `email` and database-assigned `Role`.
4. Include this token in the header of subsequent requests: `Authorization: Bearer <your_jwt_token>`

### Roles & Permissions
| Role | Allowed Actions |
| :--- | :--- |
| **VIEWER** | Can only access `/dashboard/**` endpoints. |
| **ANALYST** | Can access `/dashboard/**` and read `/records/**`. |
| **ADMIN** | Full CRUD access to `/users/**`, `/records/**`, and `/dashboard/**`. |

---

## 📊 Core API Endpoints

### 👤 User Management (Requires `ADMIN`)
* `POST /users` - Create a new user
* `GET /users` - List all users
* `PUT /users/{id}` - Update user details
* `PATCH /users/{id}/status` - Activate/Deactivate a user

### 💰 Financial Records (Requires `ADMIN` or `ANALYST`)
* `POST /records` - Create a record (Admin only)
* `GET /records` - Fetch paginated records
  * *Supported Filters:* `?type=INCOME`, `?category=FOOD`, `?startDate=2026-04-01&endDate=2026-04-10`
  * *Pagination:* `?page=0&size=10`
* `PUT /records/{id}` - Update a record (Admin only)
* `DELETE /records/{id}` - Delete a record (Admin only)

### 📈 Dashboard Analytics (Requires `ADMIN`, `ANALYST`, or `VIEWER`)
* `GET /dashboard/summary` - Returns aggregated totals (Income, Expense, Net, Category Breakdown)
* `GET /dashboard/trend` - Returns a monthly aggregation of financial flows

---

## ⚙️ Local Setup Instructions

1. **Clone the repository:**
   ```bash
   git clone https://github.com/anjalir111/Zorvyn_Assessment.git
   cd finance-backend
   ```

2. **Database Configuration:**

   Create a PostgreSQL database named `finance_db`.

   Update `src/main/resources/application.properties` with your credentials:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/finance_db
   spring.datasource.username=your_user
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Run the Application:**

   ```bash
   ./mvnw spring-boot:run
   ```

   The server will start on http://localhost:8080.

---

## 💡 Assumptions & Trade-offs

- **Mock Auth:** Password management is skipped in favor of a streamlined email-to-JWT flow to focus on backend business logic and RBAC.

- **Monthly Trends:** The `monthlyTrend()` aggregation currently evaluates records in the service layer to remain database-dialect agnostic. In a strict production environment tied exclusively to PostgreSQL, this would be refactored into a native SQL query:

  ```sql
  GROUP BY EXTRACT(MONTH FROM date)
  ```

---

## 📌 Future Enhancements

- **Testing:** Implementation of JUnit and Mockito for unit testing core services.

- **Containerization:** Adding a `Dockerfile` and `docker-compose.yml` for isolated deployments.

- **Caching:** Integrating Redis to cache dashboard summary outputs, reducing database load.

---
