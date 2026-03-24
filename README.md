# LearnTrack — Student & Course Management System

A console-based Java application for managing students, courses, and enrollments.
Built as a learning project to practise Core Java fundamentals.

---

## How to Compile and Run

### Prerequisites
- JDK 17 or later installed
- Terminal / VS Code integrated terminal

### Compile

From the project root (`LearnTrack/`):

```bash
# Windows
javac -d out -sourcepath src src\com\airtribe\learntrack\Main.java

# macOS / Linux
javac -d out -sourcepath src src/com/airtribe/learntrack/Main.java
```

### Run

```bash
# Windows
java -cp out com.airtribe.learntrack.Main

# macOS / Linux
java -cp out com.airtribe.learntrack.Main
```

### VS Code (recommended for beginners)

1. Install the **Extension Pack for Java** from the VS Code marketplace.
2. Open the `LearnTrack` folder in VS Code (`File → Open Folder`).
3. Open `Main.java`.
4. Click the ▶ **Run** button that appears above the `main` method.

---

## Project Structure

```
src/com/airtribe/learntrack/
├── Main.java                  ← Menu UI & entry point
├── entity/                    ← Data classes (Person, Student, Course, Enrollment, Trainer)
├── repository/                ← In-memory storage (ArrayList)
├── service/                   ← Business logic
├── exception/                 ← Custom exceptions
├── util/                      ← IdGenerator, InputValidator
├── constants/                 ← AppConstants, MenuOptions
└── enums/                     ← EnrollmentStatus, CourseStatus
docs/
├── Setup_Instructions.md
├── JVM_Basics.md
└── Design_Notes.md
```

---

## Features

### Student Management
- Add student (with or without email)
- View all students
- Search student by ID
- Update student details
- Deactivate student (soft-delete)

### Course Management
- Add course
- View all courses
- Search course by ID
- Activate / Deactivate course

### Enrollment Management
- Enroll a student in a course
- View all enrollments for a student
- Mark enrollment as Completed
- Mark enrollment as Cancelled

---

## Sample Data

When the application starts, it automatically loads:
- 3 sample students across 2 batches
- 2 sample courses
- 3 sample enrollments

This lets you explore all features immediately without entering data manually.
