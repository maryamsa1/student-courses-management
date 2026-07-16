# Student Course Management (Mini-System)

A console-based Java application for recording and managing semester courses. Users interact through a numbered text menu to add, view, search, total credit units, and persist courses to a plain text file.

## Deliverables

| # | Deliverable | Location |
| --- | --- | --- |
| 1 | Source code | `src/Course.java`, `src/CourseManager.java`, `src/Main.java` |
| 2 | Project report | `docs/PROJECT_REPORT.md` |
| 3 | Sample data file | `data/courses.txt` |
| 4 | Run instructions | This README |

## Prerequisites

- Java JDK 8 or later

## Build and Run

From the `src` folder:

```bash
cd src
javac *.java
java Main
```

## Sample Data

A pre-populated course list is provided at `data/courses.txt`:

```text
CSC101|Introduction To Programming|3
MTH201|Discrete Mathematics|4
ENG102|Technical Writing|2
PHY110|General Physics|3
```

Load it from the menu with option **6** (press Enter to accept the default path `../data/courses.txt`).

## File Format

Each line stores one course as three pipe-delimited fields:

```text
CODE|TITLE|UNIT
```

## Project Structure

```text
student-course-management/
├── src/
│   ├── Course.java
│   ├── CourseManager.java
│   └── Main.java
├── data/
│   └── courses.txt
├── docs/
│   └── PROJECT_REPORT.md
└── README.md
```

## Menu Options

1. Add Course
2. View All Courses
3. Search Course by Code
4. Compute Total Units
5. Save to File
6. Load from File
7. Exit
