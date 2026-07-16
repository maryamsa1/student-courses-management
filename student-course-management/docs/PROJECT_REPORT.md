# Student Course Management (Mini-System)

**Course:** [Course Name]  
**Student:** [Your Name]  
**Date:** July 15, 2026

---

## 1. Introduction

This is a console-based Java application that helps a student record and manage the courses they are taking in a semester. Through a numbered text menu, the user can add a course (code, title, and credit unit), view every course on record, search for a course by its code, compute the total number of credit units across all courses, and save or load the full course list to and from a plain text file.

The program is built around three classes, each with a single clear responsibility:

- **Course** — a simple data object holding a course's code, title, and unit value, plus helper methods for converting to and from a file-storable line of text.
- **CourseManager** — owns the in-memory list of `Course` objects and implements every core operation: adding, searching, totaling units, and saving/loading.
- **Main** — drives the text menu, reads and validates user input, and calls the appropriate `CourseManager` method for each choice.

---

## 2. Features

| Feature | How it works |
| --- | --- |
| Add Course | Prompts for code, title, and units; validates each field, rejects duplicate codes, and normalizes the title to Title Case before storing it in an `ArrayList<Course>`. |
| View All Courses | Iterates over the stored list and prints each course in an aligned, tabular format. |
| Search Course by Code | Uses a recursive method (`searchRecursive`) that checks one list index per call, moving to the next index until a match is found or the list is exhausted. |
| Compute Total Units | Uses a recursive method (`sumUnitsRecursive`) that adds the current course's units to the recursive result of the rest of the list. |
| Save to File | Writes each course as a pipe-delimited line (`CODE\|TITLE\|UNIT`) to a text file using `BufferedWriter`. |
| Load from File | Reads the file line by line with `BufferedReader`, rebuilds `Course` objects, and skips/reports any malformed lines instead of crashing. |
| Exit Program | Sets the main loop flag to false and closes the `Scanner` cleanly. |

---

## 3. Program Design

- **Classes and objects:** `Course` models a single record; `CourseManager` encapsulates the list and all operations on it, keeping `Main` focused purely on the user interface.
- **Iteration:** the main menu runs inside a `while` loop until the user selects Exit; view-all-courses uses a for-each loop to print records.
- **String processing:** course codes are trimmed and upper-cased; course titles are trimmed and converted to Title Case; blank input is rejected before it reaches business logic.
- **Invalid input handling:** menu choices, unit values, empty strings, and duplicate course codes are all validated, with clear messages guiding the user to correct their input rather than crashing the program.

---

## 4. Error Handling

The main challenge was making sure the program never crashes on bad input, since a console menu is entirely dependent on what the user types. This was handled with targeted try/catch blocks rather than one broad catch-all:

| Exception | When it occurs | How it is handled |
| --- | --- | --- |
| `NumberFormatException` | User types non-numeric text where a menu choice or unit count is expected | Caught and reported with a friendly message; the menu redisplays |
| `IllegalArgumentException` | Business-rule violations: empty course codes/titles, out-of-range unit counts, duplicate course codes | Thrown deliberately in validation logic; caught in `Main` with a clear message |
| `IOException` / `FileNotFoundException` | Saving fails (e.g., invalid path) or loading is attempted on a file that does not exist | Caught in `Main` so the program reports the problem and keeps running |
| Malformed file lines | A saved file is manually edited and a line no longer has exactly three pipe-delimited fields | That single line is skipped with a warning instead of aborting the entire load |

---

## 5. Recursion

Two operations use recursion instead of a loop, inside `CourseManager`:

### `searchRecursive(code, index)`

- **Base case 1:** `index` has passed the last element → return `null` (not found)
- **Base case 2:** the course at this index matches → return it
- **Recursive case:** move to `index + 1`

This backs the "Search Course by Code" menu option.

### `sumUnitsRecursive(index)`

- **Base case:** `index` has passed the last element → return `0`
- **Recursive case:** return the current course's units plus the recursive sum of everything after it

This backs the "Compute Total Units" menu option.

---

## 6. How to Run

From the project's `src` folder:

```bash
cd src
javac *.java
java Main
```

Use menu option 6 to load the sample data from `../data/courses.txt`.

---

## Appendix A — File Format

Each course is stored on one line using pipe delimiters:

```text
CODE|TITLE|UNIT
```

Example:

```text
CSC101|Introduction To Programming|3
MTH201|Discrete Mathematics|4
```

Rules:

- Exactly three fields per line
- Code is stored in uppercase
- Title is stored in Title Case
- Unit is a positive integer (1–6)

---

## Appendix B — Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[] args)
        -printMenu()
        -readMenuChoice(Scanner)
        -handleAddCourse()
        -handleViewAllCourses()
        -handleSearchCourse()
        -handleTotalUnits()
        -handleSaveToFile()
        -handleLoadFromFile()
    }

    class CourseManager {
        -ArrayList~Course~ courses
        +addCourse(code, title, units)
        +viewAllCourses()
        +searchByCode(code)
        +getTotalUnits()
        +saveToFile(path)
        +loadFromFile(path)
        -searchRecursive(code, index)
        -sumUnitsRecursive(index)
    }

    class Course {
        -String code
        -String title
        -int units
        +getCode()
        +getTitle()
        +getUnits()
        +toFileLine()
        +fromFileLine(line)$
        +normalizeCode(code)$
        +normalizeTitle(title)$
    }

    Main --> CourseManager : uses
    CourseManager --> Course : manages
```
