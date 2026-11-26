# Library Management System — Java

## About the Project

Library Management System is a console-based Java application designed to manage books, users, borrowing, and returns.

The project demonstrates Object-Oriented Programming (OOP) principles through a library management system.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Exception Handling
- Scanner for user input

## Main Features

- Add books to the library.
- View available books in the catalog.
- Search for books by title.
- Register students and teachers.
- Borrow and return books.
- Prevent borrowing unavailable books.
- Prevent returning books not borrowed by the user.
- Validate user information and prevent duplicate user IDs.
- Enforce borrowing limits:
  - Students: maximum 3 books.
  - Teachers: maximum 5 books.

## Object-Oriented Programming Concepts

- **Encapsulation:** Private attributes with controlled access through methods.
- **Inheritance:** `StudentAccount` and `Docente` extend the abstract `User` class.
- **Polymorphism:** Different borrowing limits depending on the user type.
- **Abstraction:** The abstract `User` class defines shared functionality.
- **Exception Handling:** Prevents invalid operations and handles user input errors.

## Project Structure

| File | Description |
|---|---|
| `Main.java` | Main application and interactive menu |
| `Biblioteca.java` | Library operations and management |
| `Book.java` | Book information and availability |
| `User.java` | Abstract user class |
| `StudentAccount.java` | Student account implementation |
| `Docente.java` | Teacher account implementation |

## How to Run

Requires Java JDK 11 or later.

1. Download or clone this repository.
2. Open the project folder in a terminal.
3. Compile the Java files:

   `javac *.java`

4. Run the application:

   `java Main`

5. Use the console menu to manage the library.

## Author
Albert Rodriguez
Computer Science Student — Hostos Community College
Aspiring Full Stack Developer
