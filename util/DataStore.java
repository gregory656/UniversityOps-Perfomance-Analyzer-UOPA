package util;

import model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for data persistence.
 * Handles loading and saving student data.
 */
public class DataStore {
    private static final String FILE_NAME = "students.dat";

    /**
     * Loads students from file.
     * @return List of students
     */
    @SuppressWarnings("unchecked")
    public static List<Student> loadStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Student>) ois.readObject();
        } catch (FileNotFoundException e) {
            // File doesn't exist, return empty list
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Saves students to file.
     * @param students List of students to save
     */
    public static void saveStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }
}
