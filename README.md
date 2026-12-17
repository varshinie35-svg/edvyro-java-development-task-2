# 📚 Library Management System

A Java-based console application that manages library books using CSV file storage. It supports adding, searching, borrowing, returning, and tracking books with due dates.

## 🚀 Features

- Load book records from CSV files.
- Add and manage library books.
- Borrow books with automatic 14-day due dates.
- Return borrowed books.
- Search books without case sensitivity.
- Track overdue books.
- Validate book and member details.
- Handle missing files, invalid records, and duplicate book IDs.
- Save library records back to CSV files.

## 🛠️ Technologies Used

- Java 17 or newer
- Object-Oriented Programming (OOP)
- CSV File Handling
- Java Collections
- Exception Handling
- Git and GitHub

## 📋 Requirements

- Java 17 or newer.
- Visual Studio Code or any Java-supported IDE.
- No external libraries required.

Check Java installation:

```powershell
java -version
javac -version
```

## ▶️ Build and Run

Compile the project:

```powershell
javac -d out src/edvyro/library/*.java
```

Run the self-check tests:

```powershell
java -cp out edvyro.library.SelfCheck
```

Run the application:

```powershell
java -cp out edvyro.library.Main data/library-records-sample.csv
```

## 🧪 Testing

The application includes automated self-check tests.

**Test Results:**
- 14 tests passed.
- 0 tests failed.

The tests cover CSV loading, duplicate records, borrowing, returning, searching, overdue books, validation, and saving/loading records.

## 🏗️ Project Structure

```text
edvyro-java-development-task-2/
│
├── data/
│   ├── library-records-sample.csv
│   ├── library-records-test.csv
│   └── README.md
│
├── src/
│   └── edvyro/
│       └── library/
│           ├── Book.java
│           ├── Status.java
│           ├── LoadResult.java
│           ├── Library.java
│           ├── CsvStore.java
│           ├── LibraryApp.java
│           ├── LibraryException.java
│           ├── Main.java
│           └── SelfCheck.java
│
├── .gitignore
├── README.md
├── rules.md
└── START-HERE.html
```

## 🧩 Design

| Class | Responsibility |
|---|---|
| Book | Stores book details and borrowing information. |
| Status | Defines available and borrowed states. |
| LoadResult | Stores loaded books and warnings. |
| Library | Handles library operations and business rules. |
| CsvStore | Reads and writes CSV records. |
| LibraryApp | Manages console interaction. |
| LibraryException | Handles application-specific errors. |
| Main | Starts the application. |
| SelfCheck | Runs automated tests. |

## ⚠️ Error Handling

- Invalid book and member IDs are rejected.
- Duplicate book IDs are handled.
- Missing CSV files generate warnings.
- Invalid CSV records are skipped with warnings.
- Borrowing an already borrowed book is refused.
- Returning an available book is refused.

## 🔮 Future Improvements

- Database integration using MySQL.
- Graphical user interface.
- User authentication.
- Book reservation system.
- Fine calculation for overdue books.
- Detailed borrowing history.

## 👩‍💻 Developer

**E. Varshini**

B.Tech Information Technology

GitHub: [@varshinie35-svg](https://github.com/varshinie35-svg)

---

*Developed as part of the EdVyro Java Development Internship Task 2.*
