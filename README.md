# 📚 Library Management System (Java CLI)

## 🔹 Overview

This is a **command-line based Library Management System** developed in Java.
It allows users to manage books using basic operations like adding, removing, searching, and viewing records.

The project demonstrates:

* Object-Oriented Programming (OOP)
* File Handling in Java
* Basic Data Structures (ArrayList)
* Input Validation & Error Handling

---

## 🔹 Features

* Add a new book
* Remove a book by ID
* Search books by title
* View all books
* Persistent storage using file system

---

## 🔹 Project Structure

```
LibraryManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── Book.java
│   ├── Library.java
│   └── FileHandler.java
│
├── books.txt
└── README.md
```

---

## 🔹 Technologies Used

* Java (JDK 8+)
* CLI (Command Line Interface)
* File Handling (BufferedReader / BufferedWriter)

---

## 🔹 How to Run

### Step 1: Navigate to source folder

```
cd src
```

### Step 2: Compile

```
javac *.java
```

### Step 3: Run

```
java Main
```

---

## 🔹 Sample Menu

```
===== Library Menu =====
1. Add Book
2. Remove Book
3. Search Book
4. View All Books
5. Exit
```

---

## 🔹 Data Storage

* All book records are stored in `books.txt`
* Format:

```
id,title,author
```

---

## 🔹 Limitations

* No GUI (CLI-based only)
* No authentication system
* No database (uses file storage)

---

## 🔹 Future Improvements

* Add Update Book feature
* Prevent duplicate IDs
* Use HashMap for faster search
* Convert to GUI (JavaFX / Swing)
* Build REST API using Spring Boot

---

## 🔹 Author

Pranjal Avasthi
B.Tech CSE (IoT)

---

## 🔹 License

This project is for educational purposes only.
