# 📝 To-Do List Application (Java)

A simple and efficient **To-Do List Application** built using Java.
This project demonstrates core **Data Structures and Algorithms (DSA)**.

---

## 🚀 Features

* ✅ Add new tasks
* 📋 View all tasks (automatically sorted)
* ❌ Remove tasks
* ✔️ Mark tasks as completed
* 🔍 Search tasks by ID
* 🔃 Automatic sorting by:

  * Priority
  * Due Date

---

## 🧠 Concepts Used

* **ArrayList** for dynamic storage
* **Linear Search** for task lookup
* **Custom Sorting (Comparator)**
* **Object-Oriented Programming (OOP)**


---

## 📂 Project Structure

```
├── Task.java          # Task model class
├── TaskManager.java   # Handles all operations (CRUD, search, sort)
├── Main.java          # Console-based interface

```

---

## ⚙️ How It Works

* Tasks are stored in an `ArrayList`
* Each task contains:

  * ID
  * Title
  * Priority
  * Due Date
  * Completion Status
* Tasks are **automatically sorted** when viewed:

  * First by priority
  * Then by due date

---

## ▶️ How to Run

### 1. Compile

```bash
javac *.java
```

### 2. Run (Console Version)

```bash
java Main
```
---

## 📸 Sample Output

```
ID: 1, Title: Study DSA, Priority: 1, Due: 2026-04-01, Status: Pending
ID: 2, Title: Build Project, Priority: 2, Due: 2026-04-05, Status: Completed
```

---

## 🎯 Future Improvements

* 💾 File storage (save/load tasks)
* 🧭 Advanced search (by title, date)
* 📊 Priority-based scheduling
* 🌐 Web or mobile version


---

## 📌 Author

**Pratiksha Savalgi**

---

## ⭐ Notes

This project is designed as a **learning-focused implementation** of DSA concepts applied to a real-world use case.

---
