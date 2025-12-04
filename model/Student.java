package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import util.Finance;

/**
 * Represents a student in the GradeLedger system.
 * Contains student ID, name, list of subjects, and financial information.
 */
public class Student implements Serializable {
    private int id;
    private String name;
    private List<Subject> subjects;
    private Finance finance;

    /**
     * Constructor for Student.
     * @param id Student ID
     * @param name Student name
     */
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.subjects = new ArrayList<>();
        this.finance = new Finance();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public Finance getFinance() {
        return finance;
    }

    /**
     * Adds a subject to the student's list.
     * @param subject The subject to add
     */
    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    /**
     * Finds a subject by name.
     * @param name The subject name
     * @return The subject if found, null otherwise
     */
    public Subject findSubject(String name) {
        for (Subject subj : subjects) {
            if (subj.getName().equals(name)) {
                return subj;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", subjects=" + subjects +
                ", finance=" + finance +
                '}';
    }
}
