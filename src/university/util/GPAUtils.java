package university.util;

import university.entities.Enrollment;
import university.entities.Student;

import java.util.Arrays;

/**
 * Допоміжні статичні методи: обчислення GPA і сортування масивів (bubble sort).
 */
public final class GPAUtils {

    private GPAUtils() {
    }

    public static double calculateGPA(int studentId, Enrollment[] allEnrollments) {
        double sum = 0;
        int graded = 0;
        for (Enrollment e : allEnrollments) {
            if (e.getStudentId() == studentId && e.getGrade().isGraded()) {
                sum += e.getGrade().getPoints();
                graded++;
            }
        }
        return graded == 0 ? 0.0 : sum / graded;
    }

    public static double averageGPAForCourse(int courseId, String semester, Enrollment[] allEnrollments) {
        double sum = 0;
        int graded = 0;
        for (Enrollment e : allEnrollments) {
            boolean semesterMatches = semester == null || e.getSemester().equalsIgnoreCase(semester);
            if (e.getCourseId() == courseId && semesterMatches && e.getGrade().isGraded()) {
                sum += e.getGrade().getPoints();
                graded++;
            }
        }
        return graded == 0 ? 0.0 : sum / graded;
    }

    /**
     * Сортує масив студентів за ПІБ у зростаючому порядку (bubble sort, in-place).
     */
    public static void bubbleSortByName(Student[] students) {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].getFullName().compareToIgnoreCase(students[j + 1].getFullName()) > 0) {
                    Student tmp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tmp;
                }
            }
        }
    }

    /**
     * Повертає топ-N студентів за GPA (спадаючий порядок), використовуючи bubble sort.
     */
    public static Student[] topNByGPA(Student[] students, Enrollment[] allEnrollments, int n) {
        int len = students.length;
        Student[] copy = Arrays.copyOf(students, len);
        double[] gpas = new double[len];
        for (int i = 0; i < len; i++) {
            gpas[i] = calculateGPA(copy[i].getId(), allEnrollments);
        }
        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1 - i; j++) {
                if (gpas[j] < gpas[j + 1]) {
                    double tmpG = gpas[j];
                    gpas[j] = gpas[j + 1];
                    gpas[j + 1] = tmpG;

                    Student tmpS = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = tmpS;
                }
            }
        }
        int size = Math.min(Math.max(n, 0), len);
        return Arrays.copyOf(copy, size);
    }
}
