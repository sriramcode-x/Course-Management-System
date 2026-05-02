# LearnTrack 

A console-based **Student & Course Management System** built with **Core Java 21**.  
Built as part of the [Airtribe AI-First Software Engineering](https://airtribe.net/) cohort to practise Java fundamentals, OOP principles, and clean code design.

---

## Features

| Module | Operations |
|--------|-----------|
| **Student** | Add (with / without email), view all, search by ID, update name & batch, deactivate |
| **Course** | Add, view all, search by ID, update name & description, toggle active/inactive |
| **Enrollment** | Enroll student in course, view by student or course, mark completed, cancel |

---

## Class Diagram

```mermaid
classDiagram
    direction TB

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +Person()
        +Person(id, firstName, lastName, email)
        +getDisplayName() String
        +getId() int
        +getEmail() String
        +toString() String
    }

    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, batch)
        +Student(id, firstName, lastName, email, batch)
        +getDisplayName() String
        +isActive() boolean
        +setActive(boolean)
    }

    class Trainer {
        -String expertise
        +Trainer(id, firstName, lastName, email, expertise)
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +Course()
        +Course(id, courseName, description, durationInWeeks)
        +isActive() boolean
        +toggleActive()
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -EnrollmentStatus status
        +Enrollment()
        +Enrollment(id, studentId, courseId, date)
        +getStatus() EnrollmentStatus
        +setStatus(EnrollmentStatus)
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class StudentService {
        -List~Student~ students
        +addStudent(firstName, lastName, batch) Student
        +addStudent(firstName, lastName, email, batch) Student
        +findStudentById(id) Student
        +listAllStudents() List~Student~
        +deactivateStudent(id)
        +updateStudent(id, firstName, lastName)
        +updateStudent(id, firstName, lastName, batch)
    }

    class CourseService {
        -List~Course~ courses
        +addCourse(name, desc, weeks) Course
        +findCourseById(id) Course
        +listAllCourses() List~Course~
        +toggleCourseStatus(id)
        +updateCourse(id, name, desc)
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enroll(studentId, courseId, date) Enrollment
        +getEnrollmentsByStudent(studentId) List~Enrollment~
        +getEnrollmentsByCourse(courseId) List~Enrollment~
        +completeEnrollment(id)
        +cancelEnrollment(id)
    }

    class IdGenerator {
        -static int studentCounter
        -static int courseCounter
        -static int enrollmentCounter
        +static getNextStudentId() int
        +static getNextCourseId() int
        +static getNextEnrollmentId() int
    }

    class InputValidator {
        +static requireNonBlank(value, fieldName) String
        +static parseIntSafe(value, fieldName) int
        +static requirePositive(value, fieldName) int
    }

    class EntityNotFoundException {
        +EntityNotFoundException(message)
    }

    class InvalidInputException {
        +InvalidInputException(message)
    }

    class Main {
        +static main(args)
        -static studentMenu()
        -static courseMenu()
        -static enrollmentMenu()
    }

    %% Inheritance
    Person <|-- Student : extends
    Person <|-- Trainer : extends

    %% Composition / Association
    EnrollmentService --> StudentService : uses
    EnrollmentService --> CourseService : uses
    EnrollmentService "1" o-- "many" Enrollment : manages
    StudentService    "1" o-- "many" Student     : manages
    CourseService     "1" o-- "many" Course      : manages
    Enrollment --> EnrollmentStatus : uses

    %% Exception hierarchy
    RuntimeException <|-- EntityNotFoundException : extends
    RuntimeException <|-- InvalidInputException   : extends

    %% UI calls services
    Main --> StudentService    : calls
    Main --> CourseService     : calls
    Main --> EnrollmentService : calls
```

---

## Project Structure

```
LearnTrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/
│       │   ├── Person.java
│       │   ├── Student.java
│       │   ├── Trainer.java
│       │   ├── Course.java
│       │   ├── Enrollment.java
│       │   └── EnrollmentStatus.java
│       ├── service/
│       │   ├── StudentService.java
│       │   ├── CourseService.java
│       │   └── EnrollmentService.java
│       ├── ui/
│       │   └── Main.java
│       ├── exception/
│       │   ├── EntityNotFoundException.java
│       │   └── InvalidInputException.java
│       └── util/
│           ├── IdGenerator.java
│           └── InputValidator.java
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

---

## How to Compile & Run

```bash
# From the project root (LearnTrack/)
find src -name "*.java" | xargs javac -d out
java -cp out com.airtribe.learntrack.ui.Main
```

See [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) for IDE-specific instructions.

---

## Key Java Concepts Demonstrated

| Concept | Where |
|---------|-------|
| Inheritance | `Student`, `Trainer` extend `Person` |
| Encapsulation | Private fields + getters/setters in all entity classes |
| Polymorphism | `getDisplayName()` overridden in `Student` and `Trainer` |
| Constructor overloading | `Student` (with/without email), `StudentService.addStudent` |
| Method overloading | `StudentService.addStudent`, `StudentService.updateStudent` |
| Static members | `IdGenerator` counters and methods |
| Enum | `EnrollmentStatus` |
| ArrayList | In-memory storage in all three service classes |
| Custom exceptions | `EntityNotFoundException`, `InvalidInputException` |
| try-catch | `readInt()` in `Main`, service validation methods |
| Separation of concerns | entity / service / ui / util / exception layers |

---

## Documentation

| File | Contents |
|------|----------|
| [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md) | JDK setup, compile & run steps |
| [`docs/JVM_Basics.md`](docs/JVM_Basics.md) | JDK vs JRE vs JVM, bytecode, WORA |
| [`docs/Design_Notes.md`](docs/Design_Notes.md) | Why ArrayList, where static/inheritance are used |

---

## Author

**Sriram** — Airtribe AI-First Software Engineering cohort  
Java 21 · Core Java · OOP Fundamentals
