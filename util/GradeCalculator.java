package util;

/**
 * Utility class for calculating grades based on marks.
 */
public class GradeCalculator {

    /**
     * Calculates the grade based on marks.
     * @param marks The marks obtained
     * @return The grade as a string
     */
    public static String calculateGrade(double marks) {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
