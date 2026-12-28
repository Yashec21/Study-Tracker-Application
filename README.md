<!-- ==================== HERO SECTION ==================== -->

<div align="center">

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&height=260&color=0:020617,30:312E81,65:7C3AED,100:06B6D4&text=STUDY%20TRACKER&fontSize=55&fontColor=FFFFFF&fontAlignY=35&desc=Your%20Time.%20Your%20Progress.%20Your%20Success.&descSize=18&descAlignY=58&animation=fadeIn" alt="Study Tracker Banner"/>

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=21&duration=2500&pause=1000&color=A78BFA&center=true&vCenter=true&width=850&lines=Track+Your+Daily+Study+Activities;Organize+Your+Learning+Journey;Analyze+Your+Study+Patterns;Export.+Review.+Improve." alt="Animated Tagline"/>

<br/>

![Java](https://img.shields.io/badge/JAVA-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-2563EB?style=for-the-badge)
![Collections](https://img.shields.io/badge/COLLECTIONS-7C3AED?style=for-the-badge)
![CSV](https://img.shields.io/badge/CSV_EXPORT-16A34A?style=for-the-badge)

![Status](https://img.shields.io/badge/STATUS-COMPLETED-22C55E?style=flat-square)
![Interface](https://img.shields.io/badge/INTERFACE-CONSOLE-0EA5E9?style=flat-square)
![Architecture](https://img.shields.io/badge/ARCHITECTURE-MODULAR-A855F7?style=flat-square)

<br/>

[![Features](https://img.shields.io/badge/FEATURES-312E81?style=for-the-badge)](#features)
[![Dashboard](https://img.shields.io/badge/DASHBOARD-312E81?style=for-the-badge)](#study-analytics)
[![Architecture](https://img.shields.io/badge/ARCHITECTURE-312E81?style=for-the-badge)](#system-architecture)
[![Demo](https://img.shields.io/badge/DEMO-312E81?style=for-the-badge)](#application-demo)
[![Run](https://img.shields.io/badge/GET_STARTED-312E81?style=for-the-badge)](#getting-started)

</div>

---

## 📖 About the Project

**Marvellous Study Tracker** is a console-based Java productivity
application designed to help students manage their daily learning
activities and understand how they spend their study time.

It provides a structured approach to recording study sessions,
generating meaningful summaries and exporting records for
offline analysis.

<div align="center">

| 🧩 Core Classes | ⚡ Menu Operations | 📊 Report Types | 📁 Export Format |
| :---: | :---: | :---: | :---: |
| **3** | **6** | **2** | **CSV** |

</div>

---

## Features

<table>
<tr>
<td width="50%" valign="top">

### 📝 Record Sessions

Create study records with subject,
duration, description and automatically
generated date.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
<td width="50%" valign="top">

### 📚 Manage Records

Display all study sessions stored
dynamically during application execution.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
</tr>

<tr>
<td width="50%" valign="top">

### 📅 Date-Wise Summary

Analyze total study duration for
individual dates using TreeMap.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
<td width="50%" valign="top">

### 📊 Subject-Wise Summary

Understand time spent on individual
subjects through sorted summaries.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
</tr>

<tr>
<td width="50%" valign="top">

### 📥 CSV Export

Export study records into CSV files
for offline reference and analysis.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
<td width="50%" valign="top">

### 🖥️ Console Navigation

Simple menu-driven interface using
Scanner and switch-case statements.

![Status](https://img.shields.io/badge/IMPLEMENTED-22C55E?style=flat-square)

</td>
</tr>
</table>

---

## Study Analytics

<div align="center">

### Sample Productivity Dashboard

| ⏱️ Study Time | 📚 Sessions | 🎯 Subjects | 📅 Study Days |
| :---: | :---: | :---: | :---: |
| **7.5 Hours** | **4** | **3** | **2** |

![Java](https://img.shields.io/badge/Java-60%25-ED8B00?style=for-the-badge&logo=openjdk)
![SQL](https://img.shields.io/badge/SQL-20%25-2563EB?style=for-the-badge)
![C++](https://img.shields.io/badge/C++-20%25-7C3AED?style=for-the-badge&logo=cplusplus)

</div>

```mermaid
pie showData
    title Study Time Distribution
    "Java" : 4.5
    "SQL" : 1.5
    "C++" : 1.5
```

<details>
<summary><b>📊 View Subject-Wise Analytics</b></summary>

<br/>

| Subject | Study Hours | Distribution |
| :--- | :---: | :--- |
| Java | 4.5 hrs | ████████████ 60% |
| SQL | 1.5 hrs | ████ 20% |
| C++ | 1.5 hrs | ████ 20% |
| **Total** | **7.5 hrs** | **100%** |

</details>

<details>
<summary><b>📅 View Date-Wise Analytics</b></summary>

<br/>

| Date | Study Duration | Progress |
| :--- | :---: | :--- |
| 2026-09-28 | 4.0 hrs | ████████ |
| 2026-09-29 | 3.5 hrs | ███████ |

</details>

> This dashboard visualizes sample data for documentation.
> The current application generates console-based reports,
> not graphical charts.

---

## System Architecture

```mermaid
flowchart TD
    A[Student / User] --> B[Console Interface]

    B --> C[StudyTrackerApp]
    C --> D[StudyTracker]

    D --> E[StudyLog Objects]
    E --> F[ArrayList Storage]

    F --> G[Date-Wise Aggregation]
    F --> H[Subject-Wise Aggregation]
    F --> I[CSV Export]

    G --> J[TreeMap]
    H --> J
    I --> K[FileWriter]

    J --> L[Study Reports]
    K --> M[(CSV File)]

    style A fill:#0f172a,color:#fff
    style B fill:#2563eb,color:#fff
    style C fill:#2563eb,color:#fff
    style D fill:#7c3aed,color:#fff
    style F fill:#0891b2,color:#fff
    style L fill:#16a34a,color:#fff
    style M fill:#16a34a,color:#fff
```

### Object-Oriented Class Design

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
        Manage records
        Generate summaries
        Export CSV
    }

    class StudyTrackerApp {
        +main(String[] args) void
        User interaction
        Menu navigation
    }

    StudyTrackerApp --> StudyTracker : controls
    StudyTracker "1" o-- "*" StudyLog : manages
```

<details>
<summary><b>🏗️ Explore Internal Class Responsibilities</b></summary>

<br/>

| Class | Layer | Responsibility |
| :--- | :--- | :--- |
| StudyLog | Model | Represents study session data |
| StudyTracker | Application Logic | Record management and reporting |
| StudyTrackerApp | Presentation | Console interaction and navigation |

</details>

---

## Application Demo

<div align="center">

![Terminal](https://img.shields.io/badge/TERMINAL-APPLICATION_PREVIEW-0F172A?style=for-the-badge&logo=windowsterminal)

</div>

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

Enter your choice:
```

<details>
<summary><b>▶ 01 — Insert Study Session</b></summary>

<br/>

```text
Enter Subject: Java Programming
Enter Duration: 2.5
Enter Description: Practiced ArrayList and TreeMap

Study log gets inserted successfully.
```

```mermaid
flowchart LR
    A[User Input] --> B[Generate Date]
    B --> C[Create StudyLog]
    C --> D[Store in ArrayList]

    style A fill:#2563eb,color:#fff
    style D fill:#16a34a,color:#fff
```

</details>

<details>
<summary><b>▶ 02 — Display Study Records</b></summary>

<br/>

```text
-----------------------------------------------
Date        Subject    Duration
-----------------------------------------------
2026-09-28  Java       2.5 Hours
2026-09-28  SQL        1.5 Hours
2026-09-29  Java       2.0 Hours
2026-09-29  C++        1.5 Hours
-----------------------------------------------
```

</details>

<details>
<summary><b>▶ 03 — Export Study Records</b></summary>

<br/>

```csv
Date,Subject,Duration of study,Description of study
2026-09-28,Java,2.5,ArrayList and TreeMap
2026-09-28,SQL,1.5,SQL Joins
2026-09-29,Java,2.0,OOP Concepts
2026-09-29,C++,1.5,Templates
```

</details>

<details>
<summary><b>▶ 04 — Generate Date-Wise Summary</b></summary>

<br/>

```text
2026-09-28 -> 4.0 Hours
2026-09-29 -> 3.5 Hours
```

</details>

<details>
<summary><b>▶ 05 — Generate Subject-Wise Summary</b></summary>

<br/>

```text
C++  -> 1.5 Hours
Java -> 4.5 Hours
SQL  -> 1.5 Hours
```

</details>

---

## ⚙️ Engineering Implementation

<details>
<summary><b>📦 ArrayList — Dynamic Data Management</b></summary>

<br/>

```java
ArrayList<StudyLog>
```

Used for storing study records dynamically in memory.

- Flexible collection size
- Object-based record storage
- Efficient appending
- Convenient record traversal

</details>

<details>
<summary><b>🌳 TreeMap — Sorted Report Generation</b></summary>

<br/>

```java
TreeMap<LocalDate, Double>
TreeMap<String, Double>
```

TreeMap aggregates study durations and maintains
sorted keys for date-wise and subject-wise reporting.

```mermaid
flowchart LR
    A[Study Records] --> B[Extract Date or Subject]
    B --> C[Accumulate Duration]
    C --> D[TreeMap]
    D --> E[Sorted Report]

    style A fill:#2563eb,color:#fff
    style D fill:#7c3aed,color:#fff
    style E fill:#16a34a,color:#fff
```

</details>

<details>
<summary><b>🧩 Object-Oriented Programming</b></summary>

<br/>

| Principle | Implementation |
| :--- | :--- |
| Encapsulation | Private attributes and getter methods |
| Classes & Objects | Individual study records and application logic |
| Constructors | Initialize StudyLog objects |
| Method Overriding | Custom toString() representation |

</details>

<details>
<summary><b>🛡️ Exception Handling & File Operations</b></summary>

<br/>

- IOException for file-related errors
- FileWriter for CSV generation
- Try-with-resources for automatic resource closing
- Separation of record management and export logic

</details>

<details>
<summary><b>⚡ Time Complexity Analysis</b></summary>

<br/>

| Operation | Time Complexity |
| :--- | :---: |
| Append Study Log | O(1) amortized |
| Display All Logs | O(n) |
| Export Records | O(n)* |
| Summary by Date | O(n log n) |
| Summary by Subject | O(n log n) |

`n` represents the number of study records.

*Assuming bounded record lengths; actual CSV writing time
depends on the amount of text exported.

</details>

---

## 🛠️ Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,vscode,idea,git,github&theme=dark" alt="Technology Stack"/>

</div>

| Technology | Implementation |
| :--- | :--- |
| Java | Core Application |
| OOP | Class-Based Architecture |
| ArrayList | Study Record Storage |
| TreeMap | Summary Generation |
| LocalDate | Date Management |
| Scanner | Console Input |
| FileWriter | CSV Export |

---

## 💾 Data Persistence

```mermaid
flowchart LR
    A[Study Session] --> B[StudyLog Object]
    B --> C[ArrayList]
    C --> D[CSV Export]
    D --> E[(CSV File)]

    style A fill:#2563eb,color:#fff
    style C fill:#7c3aed,color:#fff
    style E fill:#16a34a,color:#fff
```

> The current application stores records in memory during
> execution. CSV export supports offline reference.
> Database persistence and automatic record reloading
> are not implemented in this version.

---

## Getting Started

<details open>
<summary><b>🚀 Install and Run the Application</b></summary>

<br/>

### Prerequisites

![JDK](https://img.shields.io/badge/REQUIRED-Java_JDK-ED8B00?style=flat-square)
![IDE](https://img.shields.io/badge/OPTIONAL-Java_IDE-2563EB?style=flat-square)

### Step 1 — Verify Java Installation

```bash
java -version
javac -version
```

### Step 2 — Compile Source Files

```bash
javac *.java
```

### Step 3 — Launch Application

```bash
java StudyTrackerApp
```

Run these commands from the directory containing the
source files, assuming no package declarations.

</details>

---

## 🚀 Development Roadmap

<div align="center">

![Current Version](https://img.shields.io/badge/CURRENT_VERSION-CORE_JAVA-22C55E?style=for-the-badge)
![Future Version](https://img.shields.io/badge/FUTURE_VERSION-STUDY_MANAGEMENT_SYSTEM-7C3AED?style=for-the-badge)

</div>

```mermaid
flowchart LR
    A[Console Application]
    A --> B[GUI Version]
    B --> C[Database]
    C --> D[Study Analytics]
    D --> E[Study Management System]

    style A fill:#16a34a,color:#fff
    style B fill:#334155,color:#fff
    style C fill:#334155,color:#fff
    style D fill:#334155,color:#fff
    style E fill:#7c3aed,color:#fff
```

<details>
<summary><b>📋 View Development Checklist</b></summary>

<br/>

### Completed

- [x] Study log insertion
- [x] Display study records
- [x] Date-wise summary
- [x] Subject-wise summary
- [x] CSV export
- [x] Menu-driven interface

### Planned Enhancements

- [ ] Java Swing or JavaFX GUI
- [ ] Edit and delete records
- [ ] Search by date and subject
- [ ] MySQL integration
- [ ] Graphical reports and charts
- [ ] User authentication
- [ ] Weekly and monthly study reports

</details>

---

## 👨‍💻 Developer

<div align="center">

<img src="https://github.com/Yashec21.png?size=120" width="100" alt="Yash Patil"/>

### Yash Patil

**Computer Science & Engineering (Data Science)**

Aspiring Java Backend Developer | Software Engineer

[![GitHub](https://img.shields.io/badge/GitHub-View_Profile-181717?style=for-the-badge&logo=github)](https://github.com/Yashec21)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/yashpatilec/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Explore-0891B2?style=for-the-badge)](https://yashec21.github.io)

---

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&size=18&pause=1000&color=A78BFA&center=true&vCenter=true&width=700&lines=Track+Consistently.;Learn+Effectively.;Improve+Continuously." alt="Project Tagline"/>

⭐ If you find this project useful, consider giving it a star.

[![Back to Top](https://img.shields.io/badge/↑-BACK_TO_TOP-312E81?style=for-the-badge)](#features)

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&height=140&section=footer&color=0:06B6D4,50:7C3AED,100:020617"/>

</div>
