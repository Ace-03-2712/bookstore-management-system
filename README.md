# 📚 Bookstore Management System – Backend

A Spring Boot REST API for managing a bookstore with secure authentication, role-based access, book inventory management, and order processing.

---

## 🚀 Tech Stack
- Java 17
- Spring Boot
- Spring Security (JWT)
- Spring Data JPA
- MySQL
- Postman
- Maven

---

## 🔐 Features

### Authentication & Authorization
- User registration (ADMIN / CUSTOMER)
- JWT-based authentication
- Role-based access control

### Book Management (ADMIN)
- Add new books
- Update book details
- Delete books (only if not ordered)
- Pagination & search (by title / author)

### Order Management
- Customers can place orders
- Automatic stock reduction
- Admin can view all orders
- Admin can update order status (PENDING → SHIPPED → DELIVERED)

---

## 🧪 API Testing
All APIs are tested using **Postman** with JWT token authentication.

---

## 📦 Database Design
- User
- Book
- Order
- OrderItem

Foreign key constraints are used to maintain data integrity.

---

## 🛡 Design Decisions
- Books involved in orders are not deleted to preserve order history
- JWT used for stateless authentication
- Role-based security enforced at API level

---

## ▶️ How to Run
1. Clone the repository
2. Configure MySQL database
3. Update `application.properties`
4. Run the Spring Boot application
5. Test APIs using Postman

---

## 👤 Author
**Ace-03-2712**
