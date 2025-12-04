package model;

import java.io.Serializable;

/**
 * Represents a subject taken by a student.
 * Contains subject name, marks, and calculated grade.
 */
public class Subject implements Serializable {
    private String name;
    private double marks;
    private String grade;

    /**
     * Constructor for Subject.
     * @param name Subject name
     */
    public Subject(String name) {
        this.name = name;
        this.marks = 0.0;
        this.grade = "N/A";
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Subject{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                ", grade='" + grade + '\'' +
                '}';
    }
}
