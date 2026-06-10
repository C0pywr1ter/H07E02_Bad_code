# Exam Management System (Refactoring Project)

This project is a small Java-based Exam Management System. It serves as an exercise in identifying and correcting "bad code" practices, transitioning from an initial flawed implementation to a cleaner, more robust, and maintainable codebase.

## Project Structure

The project is organized into several packages:
- `de.tum.ise.entities`: Contains core domain models (`Person`, `Student`, `Professor`, `Exam`).
- `de.tum.ise.repository`: Data storage layers for Students and Exams using HashMaps.
- `de.tum.ise.service`: Business logic for managing students and exams (`ExamManagementService`).
- `de.tum.ise.applicaiton`: Contains the main entry point for the application.

## The Refactoring Journey

The goal of this project was to perform a "code review" on a set of initial mistakes and apply best practices.

### 1. Improved Validation and Error Handling
In the initial version, null checks were either missing or implemented inefficiently.
- **Before:** Redundant calls were made to the repository to check for existence before returning the object.
- **After:** Objects are now retrieved once, checked for null, and a `NoSuchElementException` is thrown with a descriptive message if the object is missing.

### 2. Efficiency and Cleanliness
- **Redundant Logic:** Helper functions like `studentIsNotNull` were removed as they added unnecessary complexity to simple null checks.
- **Service Layer logic:** The `ExamManagementService` was refactored to ensure that input parameters (like IDs or Matriculation Numbers) are validated before any processing occurs.

### 3. Repository Management
- Fixed potential issues in `StudentRepository` to ensure that students are correctly indexed by their matriculation number.
- Ensured that both Student and Exam repositories provide clean interfaces for CRUD operations.

## How to Run

The project uses Gradle as its build system. 

1. **Build the project:**
   ```bash
   ./gradlew build
   ```

2. **Run the application:**
   The `Main` class in `de.tum.ise.applicaiton` is the entry point. You can add test cases there to verify the service and repository logic.

## Commit History

The progression from "bad code" to the current refactored state is preserved in the git history. You can compare the current state with earlier commits (like `c6b15c2`) to see the specific changes and improvements made during the code review process.
