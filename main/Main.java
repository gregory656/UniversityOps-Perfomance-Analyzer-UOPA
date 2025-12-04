package main;

import model.Student;
import model.Subject;
import util.DataStore;
import util.Finance;
import util.GradeCalculator;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for the GradeLedger console application.
 * Provides a menu-driven interface for managing students.
 */
public class Main {
    private static List<Student> students;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            students = DataStore.loadStudents();
        } catch (Exception e) {
            System.err.println("Failed to load students: " + e.getMessage());
            students = null;
        }
        if (students == null) {
            students = new ArrayList<>();
        }
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Choose an option: ");
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addSubjectToStudent();
                    break;
                case 3:
                    enterMarks();
                    break;
                case 4:
                    recordPayment();
                    break;
                case 5:
                    displayReport();
                    break;
                case 6:
                    DataStore.saveStudents(students);
                    System.out.println("Data saved.");
                    break;
                case 7:
                    DataStore.saveStudents(students);
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== GradeLedger Menu ===");
        System.out.println("1. Add Student");
        System.out.println("2. Add Subject to Student");
        System.out.println("3. Enter Marks for Subject");
        System.out.println("4. Record Fee Payment");
        System.out.println("5. Display Student Report");
        System.out.println("6. Save Data");
        System.out.println("7. Exit");
    }

    private static void addStudent() {
        int id = getIntInput("Enter student ID: ");
        if (findStudentById(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        students.add(new Student(id, name));
        System.out.println("Student added.");
    }

    private static void addSubjectToStudent() {
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter subject name: ");
        String subjName = scanner.nextLine();
        if (student.findSubject(subjName) != null) {
            System.out.println("Subject already exists for this student.");
            return;
        }
        student.addSubject(new Subject(subjName));
        System.out.println("Subject added.");
    }

    private static void enterMarks() {
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter subject name: ");
        String subjName = scanner.nextLine();
        Subject subject = student.findSubject(subjName);
        if (subject == null) {
            System.out.println("Subject not found.");
            return;
        }
        double marks = getDoubleInput("Enter marks: ");
        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }
        subject.setMarks(marks);
        subject.setGrade(GradeCalculator.calculateGrade(marks));
        System.out.println("Marks entered. Grade: " + subject.getGrade());
    }

    private static void recordPayment() {
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        double amount = getDoubleInput("Enter payment amount: ");
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        student.getFinance().recordPayment(amount);
        System.out.println("Payment recorded.");
    }

    private static void displayReport() {
        int id = getIntInput("Enter student ID: ");
        Student student = findStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("\n--- Student Report ---");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Subjects:");
        for (Subject subj : student.getSubjects()) {
            System.out.println("  " + subj.getName() + ": " + subj.getMarks() + " (" + subj.getGrade() + ")");
        }
        Finance fin = student.getFinance();
        System.out.println("Total Fees: " + fin.getTotalFees());
        System.out.println("Paid: " + fin.getPaid());
        System.out.println("Balance: " + fin.getBalance());
    }

    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
