# Student Management System (Java)

This is a **console-based Student Management System** built in Java.  
The program allows you to **insert, search, remove, and display student data** dynamically.  
It was created as a learning project to practice **Object-Oriented Programming (OOP)** and **Java fundamentals**.

---

## 🚀 Features
- 📌 **Insert new student** (name, age, year of birth, grade, GPA, ID).
- 🔍 **Search for a student** by ID.
- 🗑️ **Remove student** by ID.
- 📑 **Show all student data**.
- 📈 **Dynamic resizing of the array** when capacity is exceeded.

---

## 🛠️ OOP & Java Principles Used
- **Encapsulation**:  
  Each student has private fields (`name`, `age`, `yearOfBirth`, `grade`, `GPA`, `ID`) with public getters and setters.
  
- **Abstraction**:  
  Operations like `InsertStudents()`, `RemoveStudent()`, and `ShowAllStudentsData()` hide the details of managing the array.

- **Modularity**:  
  Classes are separated into:
  - `Student`: holds student details.  
  - `Array`: manages storage, searching, deletion, and resizing.  
  - `MAIN`: handles user interaction (menu-driven interface).

- **Dynamic Memory Handling**:  
  Implemented a **custom resizing mechanism** that doubles the array capacity when it becomes full (similar to `ArrayList` in Java).

---

## 📚 What I Learned
- How to **use classes and objects** in Java effectively.  
- The difference between **static and instance members**.  
- Implementing **custom array resizing logic** (simulating Java’s `ArrayList`).  
- Building a **menu-driven console program** with `Scanner`.  
- Applying **basic OOP principles** in practice.  

---

## ▶️ How to Run
1. Clone this repository:
   ```bash
   git clone https://github.com/YOUR-USERNAME/student-management-system-java.git
