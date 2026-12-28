# 📚 Study Tracker Application

A console-based Java application designed to help students record, track, summarize, and export their daily study activities.

## 📌 Project Overview

The **Marvellous Study Tracker** allows students to maintain study records containing:

- Date
- Subject
- Study <div align="center">

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&height=230&color=0:0F172A,50:1D4ED8,100:06B6D4&text=Study%20Tracker&fontSize=55&fontColor=FFFFFF&fontAlignY=36&desc=Track%20Your%20Time%20.%20Understand%20Your%20Progress&descSize=18&descAlignY=60&animation=fadeIn" alt="Study Tracker"/>

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&size=20&duration=2500&pause=900&color=38BDF8&center=true&vCenter=true&width=800&lines=Record+Daily+Study+Activities;Track+Subject-Wise+Study+Hours;Generate+Study+Summaries;Export+Records+to+CSV" alt="Application Features"/>

<br/>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Architecture-OOP-2563EB?style=for-the-badge)
![Collections](https://img.shields.io/badge/Java-Collections-7C3AED?style=for-the-badge)
![CSV](https://img.shields.io/badge/Data_Export-CSV-16A34A?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-success?style=for-the-badge)

<br/>

| Core Classes | Menu Operations | Summary Types | Export Format |
| :---: | :---: | :---: | :---: |
| **3** | **6** | **2** | **CSV** |

---

[![Features](https://img.shields.io/badge/01-FEATURES-0F172A?style=for-the-badge)](#features)
[![Architecture](https://img.shields.io/badge/02-ARCHITECTURE-0F172A?style=for-the-badge)](#system-architecture)
[![Demo](https://img.shields.io/badge/03-DEMO-0F172A?style=for-the-badge)](#application-demo)
[![Installation](https://img.shields.io/badge/04-INSTALLATION-0F172A?style=for-the-badge)](#getting-started)

</div>

---

## 📖 Project Overview

**Marvellous Study Tracker** is a console-based Java application
that helps students record, organize and analyze their daily
study activities.

The application transforms individual study sessions into
meaningful date-wise and subject-wise summaries, with support
for exporting records into CSV format.

The project demonstrates practical implementation of:

- Core Java and Object-Oriented Programming
- Java Collections Framework
- File Handling and Exception Handling
- Java Date & Time API
- Data Aggregation and Reporting
- Modular Application Architecture

---

## Features

> Click on any feature to explore its functionality.

<details>
<summary><b>📝 Study Log Management</b></summary>

<br/>

Record study sessions containing:

| Field | Data Type |
| :--- | :--- |
| Date | LocalDate |
| Subject | String |
| Duration | double |
| Description | String |

- Automatically captures the current date.
- Accepts subject, study duration and description.
- Creates a StudyLog object.
- Stores records dynamically in an ArrayList.

</details>

<details>
<summary><b>📋 Display Study Records</b></summary>

<br/>

- Displays all study sessions stored during execution.
- Retrieves records from the ArrayList.
- Uses the overridden `toString()` method for readable output.

</details>

<details>
<summary><b>📅 Date-Wise Reports</b></summary>

<br/>

Calculates total study duration for each date using:

```java
TreeMap<LocalDate, Double>
```

| Date | Total Study Hours |
| :--- | ---: |
| 2026-09-28 | 4.0 |
| 2026-09-29 | 3.5 |

Study sessions with the same date are accumulated.

</details>

<details>
<summary><b>📊 Subject-Wise Reports</b></summary>

<br/>

Calculates total study duration for each subject using:

```java
TreeMap<String, Double>
```

| Subject | Total Study Hours |
| :--- | ---: |
| Java | 4.5 |
| SQL | 1.5 |
| C++ | 1.5 |

Study sessions belonging to the same subject are accumulated.

</details>

<details>
<summary><b>📥 CSV File Export</b></summary>

<br/>

- Exports study records into CSV format.
- Uses FileWriter for file operations.
- Handles IOException.
- Uses try-with-resources for automatic resource management.
- Supports offline review using spreadsheet applications.

</details>

---

## System Architecture

```mermaid
flowchart TD
    A[User] --> B[StudyTrackerApp]
    B --> C[StudyTracker]

    C --> D[ArrayList of StudyLog Objects]
    C --> E[Date-Wise Summary]
    C --> F[Subject-Wise Summary]
    C --> G[CSV Export]

    D --> H[StudyLog]
    E --> I[TreeMap of LocalDate and Double]
    F --> J[TreeMap of String and Double]
    G --> K[FileWriter]
    K --> L[CSV File]

    style A fill:#0f172a,color:#fff
    style B fill:#2563eb,color:#fff
    style C fill:#7c3aed,color:#fff
    style D fill:#0891b2,color:#fff
    style L fill:#16a34a,color:#fff
```

### Class Architecture

```mermaid
classDiagram
    class StudyLog {
        -LocalDate date
        -String subject
        -double duration
        -String description
        +getDate() LocalDate
        +getSubject() String
        +getDuration() double
        +getDescription() String
        +toString() String
    }

    class StudyTracker {
        Manage study logs
        Display records
        Generate summaries
        Export CSV
    }

    class StudyTrackerApp {
        +main(String[] args) void
        Display menu
        Read user choice
    }

    StudyTrackerApp --> StudyTracker : controls
    StudyTracker "1" o-- "*" StudyLog : manages
```

<details>
<summary><b>Explore Class Responsibilities</b></summary>

<br/>

| Class | Responsibility |
| :--- | :--- |
| StudyLog | Represents individual study session data |
| StudyTracker | Manages records, reports and CSV export |
| StudyTrackerApp | Handles the console interface and user interaction |

</details>

---

## Application Demo

### 🖥️ Console Interface

```text
╔══════════════════════════════════════════════╗
║         MARVELLOUS STUDY TRACKER             ║
╠══════════════════════════════════════════════╣
║                                              ║
║  1. Insert New Study Log                     ║
║  2. View All Study Logs                      ║
║  3. Export Study Logs to CSV                 ║
║  4. Summary by Date                          ║
║  5. Summary by Subject                       ║
║  6. Exit Application                         ║
║                                              ║
╚══════════════════════════════════════════════╝

Enter your choice:
```

<details>
<summary><b>▶ Demo 1 — Insert Study Log</b></summary>

<br/>

```text
Enter Subject     : Java Programming
Enter Duration    : 2.5
Enter Description : Practiced Java Collections

Study log inserted successfully.
```

</details>

<details>
<summary><b>▶ Demo 2 — View All Study Logs</b></summary>

<br/>

```text
Date        Subject   Duration    Description
---------------------------------------------------
2026-09-28  Java      2.5 Hours   Collections
2026-09-28  SQL       1.5 Hours   SQL Joins
2026-09-29  C++       1.5 Hours   Templates
2026-09-29  Java      2.0 Hours   OOP Concepts
---------------------------------------------------
```

</details>

<details>
<summary><b>▶ Demo 3 — Export CSV</b></summary>

<br/>

```csv
Date,Subject,Duration of study,Description of study
2026-09-28,Java,2.5,Collections
2026-09-28,SQL,1.5,SQL Joins
2026-09-29,C++,1.5,Templates
2026-09-29,Java,2.0,OOP Concepts
```

</details>

---

## 📊 Sample Study Analytics

<div align="center">

| Total Sessions | Total Study Hours | Subjects | Study Days |
| :---: | :---: | :---: | :---: |
| **4** | **7.5 hrs** | **3** | **2** |

</div>

### Subject Distribution

```mermaid
pie showData
    title Sample Study Hours by Subject
    "Java - 4.5 Hours" : 4.5
    "SQL - 1.5 Hours" : 1.5
    "C++ - 1.5 Hours" : 1.5
```

### Date-Wise Progress

| Date | Study Hours | Visual Progress |
| :--- | ---: | :--- |
| 28 Sep 2026 | 4.0 hrs | ████████ |
| 29 Sep 2026 | 3.5 hrs | ███████ |

> These visualizations demonstrate sample study data.
> The current console application generates text summaries,
> not graphical charts.

---

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start Application]) --> B[Create StudyTracker Object]
    B --> C[Display Menu]
    C --> D{Select Operation}

    D -->|1| E[Insert Study Log]
    D -->|2| F[Display All Logs]
    D -->|3| G[Export CSV]
    D -->|4| H[Summary by Date]
    D -->|5| I[Summary by Subject]
    D -->|6| J([Exit Application])

    E --> C
    F --> C
    G --> C
    H --> C
    I --> C

    style A fill:#16a34a,color:#fff
    style D fill:#d97706,color:#fff
    style J fill:#dc2626,color:#fff
```

---

## 🧠 Data Structures & Technical Implementation

<details>
<summary><b>📦 ArrayList — Dynamic Record Storage</b></summary>

<br/>

```java
ArrayList<StudyLog> logs;
```

**Why ArrayList?**

- Supports dynamic record insertion.
- Stores complete StudyLog objects.
- Provides convenient iteration and traversal.
- Does not require a fixed number of records.

</details>

<details>
<summary><b>🌳 TreeMap — Sorted Data Aggregation</b></summary>

<br/>

```java
TreeMap<LocalDate, Double>
TreeMap<String, Double>
```

TreeMap is used to generate sorted summaries.

```mermaid
flowchart LR
    A[Study Logs] --> B[Extract Key]
    B --> C[Accumulate Duration]
    C --> D[TreeMap]
    D --> E[Sorted Summary]

    style A fill:#2563eb,color:#fff
    style D fill:#7c3aed,color:#fff
    style E fill:#16a34a,color:#fff
```

**Why TreeMap instead of HashMap?**

TreeMap maintains keys in sorted order, allowing reports
to be presented in chronological or alphabetical order.

</details>

<details>
<summary><b>⚡ Algorithm Complexity</b></summary>

<br/>

| Operation | Time Complexity |
| :--- | :--- |
| Append Study Log | O(1) amortized |
| Display All Logs | O(n) |
| Export All Logs | O(n)* |
| Date-Wise Summary | O(n log n) |
| Subject-Wise Summary | O(n log n) |

`n` represents the number of stored study sessions.

*CSV export assumes bounded record lengths. Actual writing
time depends on the total amount of text exported.

</details>

<details>
<summary><b>🧩 Object-Oriented Programming</b></summary>

<br/>

| OOP Concept | Application |
| :--- | :--- |
| Encapsulation | Private StudyLog attributes and getters |
| Classes & Objects | StudyLog, StudyTracker, StudyTrackerApp |
| Constructor | Initializes study session data |
| Method Overriding | Custom toString() implementation |

</details>

<details>
<summary><b>🛡️ Exception & Resource Handling</b></summary>

<br/>

- IOException handles file-related errors.
- Try-with-resources automatically closes FileWriter.
- File export is separated from record management.

</details>

---

## 🛠️ Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,vscode,idea,git,github&theme=dark" alt="Java Development Tools"/>

</div>

| Technology | Purpose |
| :--- | :--- |
| Java | Application development |
| ArrayList | Dynamic data storage |
| TreeMap | Sorted report generation |
| LocalDate | Date management |
| Scanner | Console input |
| FileWriter | CSV export |
| Exception Handling | File error management |

---

## 💾 Data Storage

```mermaid
flowchart LR
    A[User Input] --> B[StudyLog Object]
    B --> C[ArrayList]
    C --> D[CSV Export]
    D --> E[(CSV File)]

    style C fill:#7c3aed,color:#fff
    style E fill:#16a34a,color:#fff
```

> Study records are maintained in memory while the application
> is running. CSV export provides offline reference, but the
> current implementation does not use a database or automatically
> reload study records from CSV.

---

## Getting Started

<details open>
<summary><b>⚙️ Installation and Execution Guide</b></summary>

<br/>

### Prerequisites

- Java Development Kit (JDK)
- Terminal or Java-compatible IDE

### Check Java Installation

```bash
java -version
javac -version
```

### Compile the Application

Navigate to the directory containing the Java source files.

```bash
javac *.java
```

### Execute

```bash
java StudyTrackerApp
```

These commands assume the source files are located together
and do not declare a Java package.

</details>

---

## 🚀 Development Roadmap

| Feature | Implementation Status |
| :--- | :---: |
| Study Log Insertion | 🟢 Completed |
| Record Display | 🟢 Completed |
| Date-Wise Summary | 🟢 Completed |
| Subject-Wise Summary | 🟢 Completed |
| CSV Export | 🟢 Completed |
| Edit and Delete Logs | 🟡 Planned |
| Java Swing / JavaFX GUI | 🟡 Planned |
| Database Integration | 🟡 Planned |
| Graphical Analytics | 🟡 Planned |
| User Authentication | 🟡 Planned |

<details>
<summary><b>Explore Future System Architecture</b></summary>

<br/>

```mermaid
flowchart LR
    A[Core Java Console] --> B[GUI Application]
    B --> C[Database Integration]
    C --> D[Reports and Analytics]
    D --> E[Study Management System]

    style A fill:#16a34a,color:#fff
    style B fill:#2563eb,color:#fff
    style C fill:#2563eb,color:#fff
    style D fill:#7c3aed,color:#fff
    style E fill:#0891b2,color:#fff
```

These enhancements are planned for future versions.

</details>

---

## 🎯 Learning Outcomes

- Applying Java OOP to practical applications.
- Using ArrayList and TreeMap effectively.
- Working with data aggregation and reporting.
- Implementing file handling and CSV export.
- Using Java Date & Time API.
- Understanding modular software architecture.

---

## 👨‍💻 Author

<div align="center">

### Yash Patil

**Computer Science & Engineering (Data Science)**

Java • Backend Development • Data Structures • Software Engineering

[![GitHub](https://img.shields.io/badge/GitHub-View_Profile-181717?style=for-the-badge&logo=github)](https://github.com/Yashec21)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/yashpatilec/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Explore-0891B2?style=for-the-badge)](https://yashec21.github.io)

---

**Track Your Learning. Understand Your Progress. Improve Every Day.**

⭐ If you find this project useful, consider giving it a star.

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&height=130&section=footer&color=0:06B6D4,50:1D4ED8,100:0F172A"/>

</div>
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
