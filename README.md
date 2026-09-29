# 📚 Study Tracker Application

A console-based Java application designed to help students record, track, summarize, and export their daily study activities.

## 📌 Project Overview

The **Marvellous Study Tracker** allows students to maintain study records containing:

- Date
- Subject
- Study duration
- Description

The application provides a menu-driven console interface through which users can:

1. Insert a new study log
2. Display all study logs
3. Export study logs to a CSV file
4. Generate a summary by date
5. Generate a summary by subject
6. Exit the application

The project demonstrates practical use of **Core Java, Object-Oriented Programming, Collections Framework, File I/O, Exception Handling, and the Java Date & Time API**.

---

## 🎯 Objective

The main objective of this project is to provide a simple utility for students to maintain their daily study records and understand their study activity through date-wise and subject-wise summaries.

---

## ✨ Features

### 1. Insert Study Log
Records a study session with:

- Automatically generated current date
- Subject
- Duration in hours
- Study description

### 2. Display All Logs
Displays all study sessions currently stored in memory.

### 3. Summary by Date
Calculates the total study duration for each date using:

```text
TreeMap<LocalDate, Double>
```

### 4. Summary by Subject
Calculates the total study duration for each subject using:

```text
TreeMap<String, Double>
```

### 5. Export to CSV
Exports the stored study logs into a CSV file for offline reference.

### 6. Menu-Driven Interface
Uses a console menu and `switch-case` navigation.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| OOP | Classes, objects, constructors and encapsulation |
| ArrayList | Store study logs dynamically in memory |
| TreeMap | Generate date-wise and subject-wise summaries |
| LocalDate | Automatically capture the current date |
| Scanner | Read user input |
| FileWriter | Write study logs to CSV |
| Exception Handling | Handle file-related errors |
| CSV | Offline data export |

---

## 🏗️ Project Architecture

The project is organized into three main classes:

```text
                    StudyTrackerApp
                         |
                         | creates / controls
                         v
                    StudyTracker
                         |
                         | manages
                         v
                ArrayList<StudyLog>
                         |
                         | stores multiple
                         v
                     StudyLog
```

### StudyLog

Represents one study session.

**Attributes:**

- `LocalDate date`
- `String subject`
- `double duration`
- `String description`

**Methods:**

- Constructor
- `getDate()`
- `getSubject()`
- `getDuration()`
- `getDescription()`
- `toString()`

### StudyTracker

Responsible for managing study records.

**Main responsibilities:**

- Insert logs
- Display logs
- Generate summaries
- Export CSV

### StudyTrackerApp

Main application class.

**Responsibilities:**

- Contains `main()`
- Creates the `StudyTracker` object
- Displays the menu
- Reads the user's choice
- Calls the required `StudyTracker` operation

---

## 🔄 Application Flow

```text
Start Application
       |
       v
Create StudyTracker Object
       |
       v
Display Main Menu
       |
       +-------------------------------+
       |                               |
       v                               |
Select User Option                     |
       |                               |
       +---- 1. Insert Study Log ------+
       |          |
       |          v
       |     Read subject
       |     Read duration
       |     Read description
       |     Get current date
       |          |
       |          v
       |     Create StudyLog
       |          |
       |          v
       |     Add to ArrayList
       |
       +---- 2. Display Logs
       |
       +---- 3. Export to CSV
       |
       +---- 4. Summary by Date
       |
       +---- 5. Summary by Subject
       |
       +---- 6. Exit
                    |
                    v
                  End
```

The menu continues until the user selects **6 - Exit**.

---

## 🧠 Data Structures Used

### ArrayList

The project uses:

```java
ArrayList<StudyLog>
```

to store study logs.

Why?

- The number of study logs is dynamic.
- Records can be added during execution.
- It provides convenient methods such as `add()`.
- It stores complete `StudyLog` objects.

### TreeMap

Two TreeMaps are used for summaries.

#### Summary by Date

```java
TreeMap<LocalDate, Double>
```

```text
Key   → Date
Value → Total study duration
```

Example:

```text
2026-09-28 → 5.0 hours
2026-09-29 → 3.5 hours
```

#### Summary by Subject

```java
TreeMap<String, Double>
```

```text
Key   → Subject
Value → Total study duration
```

Example:

```text
Java → 5.0 hours
SQL  → 2.0 hours
C++  → 3.0 hours
```

If the same date or subject occurs multiple times, the durations are accumulated in the summary.

---

## 💾 Data Storage

The current implementation stores study logs **in memory using an ArrayList** while the application is running.

The application also provides CSV export for offline reference.

```text
StudyLog
   |
   v
ArrayList
   |
   v
ExportToCSV()
   |
   v
CSV File
```

> Note: The current version does not use a permanent database.

---

## 📄 CSV Export

The exported CSV contains:

```text
Date,Subject,Duration of study,Description of study
```

Example:

```text
2026-09-28,Java,2.5,Practiced ArrayList and TreeMap
2026-09-28,SQL,1.5,Revised SQL Joins
```

---

## ▶️ How to Run

### Prerequisites

Install:

- Java JDK
- Git (optional, for GitHub)

Check Java:

```bash
java -version
javac -version
```

### Compile

If the source files are in the same directory:

```bash
javac *.java
```

### Run

If the main class is `StudyTrackerApp`:

```bash
java StudyTrackerApp
```

If you have not yet renamed the current main class and it is still `program868`:

```bash
javac program868.java
java program868
```

---

## 🖥️ Example Console Flow

```text
-----------------------------------------
-- Welcome to Marvellous Study Tracker --
-----------------------------------------

1 : Insert new study log
2 : View all study logs
3 : Export study log to CSV
4 : Summary of study log by date
5 : Summary of study log by subject
6 : Exit the application
```

Example:

```text
Enter Subject: Java Programming
Enter Duration: 2.5
Enter Description: Practiced ArrayList and TreeMap

Study log gets inserted successfully
```

---

## 🧩 OOP Concepts Demonstrated

### Encapsulation

StudyLog attributes are private:

```java
private LocalDate date;
private String subject;
private double duration;
private String description;
```

Access is provided through getter methods.

### Classes and Objects

The project uses separate classes for data and application logic.

Example:

```java
StudyLog studyLog =
    new StudyLog(date, subject, duration, description);
```

### Constructor

The `StudyLog` constructor initializes the study session data.

### Method Overriding

`toString()` is overridden to provide meaningful study-log output.

---

## ⚠️ Exception Handling

File export uses exception handling because file operations can fail.

The project handles:

```java
IOException
```

and uses **try-with-resources** for `FileWriter`.

This ensures the file resource is automatically closed after the operation.

---

## ⏱️ Time Complexity

For `SummaryByDate()`:

- Iterating through `n` study logs: `n` operations
- Inserting/searching in a `TreeMap`: `O(log n)` per operation
- Overall complexity: approximately

```text
O(n log n)
```

The same aggregation approach is used for `SummaryBySubject()`.

---

## 🚀 Future Enhancements

Possible improvements for future versions:

- [ ] GUI using Java Swing or JavaFX
- [ ] Search logs by subject
- [ ] Search logs by date
- [ ] Edit study logs
- [ ] Delete study logs
- [ ] MySQL/database integration
- [ ] Graphical reports
- [ ] Bar charts and pie charts
- [ ] User authentication
- [ ] Monthly and weekly study reports

These are planned enhancements; they are not part of the current console-based implementation.

---

## 📁 Recommended Repository Structure

```text
Marvellous-Study-Tracker/
│
├── src/
│   └── com/
│       └── yash/
│           └── studytracker/
│               ├── StudyLog.java
│               ├── StudyTracker.java
│               └── StudyTrackerApp.java
│
├── screenshots/
│   ├── menu.png
│   ├── insert-log.png
│   ├── display-logs.png
│   ├── summary-by-date.png
│   ├── summary-by-subject.png
│   └── csv-export.png
│
├── docs/
│   ├── Project-Documentation.pdf
│   └── Interview-QA.pdf
│
├── .gitignore
├── LICENSE
└── README.md
```

---

## 📚 Documentation

Project documentation should contain:

- Project overview
- Key features
- Technologies used
- Project flow
- Class responsibilities
- Example usage
- Interview explanation

Place the project documentation inside:

```text
docs/
```

---

## 🔮 Future Project Direction

The current version is intentionally a **Core Java console application**.

A future version can evolve into a larger application:

```text
Console Application
       |
       v
GUI Application
       |
       v
Database Integration
       |
       v
Reports & Analytics
       |
       v
Complete Study Management System
```

---

## 👨‍💻 Author

**Yash Patil**

Computer Science & Engineering (Data Science)

### Skills Demonstrated

- Java
- Object-Oriented Programming
- Data Structures
- Collections Framework
- File Handling
- Exception Handling
- Problem Solving

---

## ⭐ Learning Outcome

This project helped strengthen practical understanding of:

- Java OOP
- Collections Framework
- ArrayList
- TreeMap
- File I/O
- Exception Handling
- Date and Time API
- Menu-driven application development
- Basic application architecture

---

## 📌 Project Status

**Status:** Completed – Core Java Console Application

The current version focuses on study-log management, summaries, and CSV export.
