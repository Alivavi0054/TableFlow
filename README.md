# TableFlow — Restaurant Ordering & Table Management

![Restaurant Services](docs/banner.png)

A full-stack **Restaurant Service & Ordering System** featuring a Spring Boot 3.3 REST API backend (Java 21, JWT authentication, Swagger/OpenAPI) and a multi-role web frontend for **Customers**, **Waiters**, and **Admins**.

---

## What it does

| Role / Module | Capabilities |
| :--- | :--- |
| **Customers** | Register, log in, update profile details, browse menu categories and items, and place orders (`main.html`, `customerRegister.html`, `customerProfile.html`, `customerUpdate.html`). |
| **Waiters** | Manage assigned tables and active customer orders (`waiter.html`). |
| **Admins** | Manage menu categories, items, tables, waiters, customers, and uploaded media (`admin.html`). |
| **API & Docs** | JWT-secured REST controllers for auth, categories, menu items, tables, orders, waiters, customers, and files, documented with SpringDoc OpenAPI. |

---

## Tech stack

- **Backend:** Java 21, Spring Boot 3.3.2, Spring Web, Spring Security + JWT (`jjwt`), ModelMapper, Lombok, Spring Boot Actuator, SpringDoc OpenAPI (Swagger UI)
- **Frontend:** HTML5, CSS3, JavaScript (`frontend/`)

---

## Getting started

### Backend

```sh
cd backend/bookshopping
./mvnw spring-boot:run
```

Once running, Swagger UI is available at `http://localhost:8080/swagger-ui.html`.

### Frontend

Open `frontend/main.html` (or `frontend/login.html`) in your browser, or serve the `frontend/` directory with any local static server (such as VS Code Live Server).

---

## License

This project is licensed under the [MIT License](LICENSE).
