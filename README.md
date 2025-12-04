# GradeLedger

A console-based Java application for managing student grades, subjects, and financial records in an educational institution.

## Features

- **Student Management**: Add and manage student records with unique IDs
- **Subject Tracking**: Add multiple subjects to each student
- **Grade Calculation**: Automatic grade assignment based on marks (A-F scale)
- **Financial Management**: Track student fees, payments, and balances
- **Data Persistence**: Save and load student data to/from file
- **Interactive Menu**: User-friendly console interface

## Project Structure

```
GradeLedger/
├── main/
│   └── Main.java              # Main application entry point
├── model/
│   ├── Student.java           # Student entity class
│   └── Subject.java           # Subject entity class
├── util/
│   ├── DataStore.java         # Data persistence utilities
│   ├── Finance.java           # Financial calculation utilities
│   └── GradeCalculator.java   # Grade calculation utilities
├── TODO.md                    # Project task list
└── README.md                  # This file
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line interface (Windows Command Prompt, PowerShell, or similar)

### Installation

1. Clone or download the project files
2. Navigate to the project directory:
   ```bash
   cd path/to/GradeLedger
   ```

### Running the Application

1. Compile the Java files:
   ```bash
   javac -cp . main/Main.java
   ```

2. Run the application:
   ```bash
   java -cp . main.Main
   ```

## Usage

The application presents a menu-driven interface with the following options:

1. **Add Student**: Create a new student record with ID and name
2. **Add Subject to Student**: Add a subject to an existing student's record
3. **Enter Marks for Subject**: Input marks for a student's subject (automatically calculates grade)
4. **Record Fee Payment**: Record a payment towards student fees
5. **Display Student Report**: View comprehensive student information including subjects, grades, and financial status
6. **Save Data**: Persist current data to file
7. **Exit**: Save data and close the application

### Grade Scale

- A: 90-100
- B: 80-89
- C: 70-79
- D: 60-69
- F: Below 60

## Data Persistence

Student data is automatically saved to `students.dat` in the project root directory. The application loads existing data on startup and saves changes when explicitly requested or when exiting.

## Classes Overview

### Main Classes

- **Main**: Entry point with menu system and user interaction
- **Student**: Represents a student with ID, name, subjects list, and financial information
- **Subject**: Represents a subject with name, marks, and calculated grade
- **Finance**: Handles financial calculations (total fees, payments, balance)
- **DataStore**: Manages data serialization and file I/O
- **GradeCalculator**: Provides grade calculation logic

### Key Methods

- `Student.addSubject(Subject)`: Adds a subject to student's subject list
- `Student.findSubject(String)`: Finds a subject by name
- `Finance.recordPayment(double)`: Records a payment
- `GradeCalculator.calculateGrade(double)`: Calculates grade from marks
- `DataStore.loadStudents()`: Loads student data from file
- `DataStore.saveStudents(List<Student>)`: Saves student data to file

## Error Handling

The application includes robust error handling for:
- Invalid user input (non-numeric values)
- File I/O operations
- Null pointer exceptions during data loading
- Duplicate student IDs and subject names

## Contributing

To contribute to this project:

1. Ensure all changes compile without errors
2. Test new features thoroughly
3. Follow the existing code style and structure
4. Update this README if new features are added

## License

This project is open source and available under the MIT License.

## Author

GradeLedger - Console-based Student Management System
