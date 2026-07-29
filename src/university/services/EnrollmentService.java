package university.services;

import university.entities.Enrollment;

import java.util.Arrays;

public class EnrollmentService {

    private Enrollment[] enrollments;
    private int count;
    private int nextId;

    public EnrollmentService() {
        enrollments = new Enrollment[8];
        count = 0;
        nextId = 1;
    }

    private void ensureCapacity() {
        if (count == enrollments.length) {
            enrollments = Arrays.copyOf(enrollments, enrollments.length * 2);
        }
    }

    public Enrollment enroll(int studentId, int courseId, String semester) {
        ensureCapacity();
        Enrollment e = new Enrollment(nextId, studentId, courseId, semester);
        enrollments[count++] = e;
        nextId++;
        return e;
    }

    public Enrollment[] getAll() {
        return Arrays.copyOf(enrollments, count);
    }

    public Enrollment findById(int id) {
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getId() == id) {
                return enrollments[i];
            }
        }
        return null;
    }

    public Enrollment[] findByStudent(int studentId) {
        Enrollment[] result = new Enrollment[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getStudentId() == studentId) {
                result[idx++] = enrollments[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public Enrollment[] findByCourse(int courseId) {
        Enrollment[] result = new Enrollment[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getCourseId() == courseId) {
                result[idx++] = enrollments[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public Enrollment[] findUnpaid() {
        Enrollment[] result = new Enrollment[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (!enrollments[i].isPaid()) {
                result[idx++] = enrollments[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    enrollments[j] = enrollments[j + 1];
                }
                enrollments[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
}
