# 📚 Library Management System (LMS)

A simple **Java-based Library Management System** demonstrating SOLID design principles, separation of concerns, and clean OOP architecture.

---

## 🧱 Project Structure


### ✨ Key Features

- **Admin** can add, remove, update, and search books.
- **Patron** can borrow, return, and view book history.
- **Library Service** handles all operations for add/remove/update/return.
- **Search Service** provides search by ISBN, title, and author.
- **SOLID** and modular design with Dependency Injection.

---

## 🧠 Design Principles Applied

| Principle | Description |
|------------|-------------|
| **S - Single Responsibility** | Each class has one well-defined responsibility. |
| **O - Open/Closed** | Add new functionality without modifying existing code. |
| **L - Liskov Substitution** | Subclasses can replace their parents safely. |
| **I - Interface Segregation** | Each role uses only interfaces it needs. |
| **D - Dependency Inversion** | High-level modules depend on abstractions, not concretes. |

---

## 🧩 Class Diagram

![img.png](img.png)


🧪 How to Run
javac Main.java
java Main

Example output:
 ```Book added to library: Java Programming
 Book added to library: Python Programming
 Search by ISBN: Found Java Programming
 Patron borrowed: Python Programming
 Book returned to library: Python Programming
Patron returned: Python Programming```


