package university.services;

import university.entities.Student;
import university.enums.StudentStatus;

import java.util.Arrays;

/**
 * Зберігання і CRUD-операції для студентів у масиві з динамічним розширенням.
 */
public class StudentService {

    private Student[] students;
    private int count;
    private int nextId;

    public StudentService() {
        students = new Student[8];
        count = 0;
        nextId = 1;
    }

    private void ensureCapacity() {
        if (count == students.length) {
            students = Arrays.copyOf(students, students.length * 2);
        }
    }

    public Student addStudent(String fullName, String email, int year, StudentStatus status) {
        ensureCapacity();
        Student s = new Student(nextId, fullName, email, year, status);
        students[count++] = s;
        nextId++;
        return s;
    }

    public Student[] getAll() {
        return Arrays.copyOf(students, count);
    }

    public int getCount() {
        return count;
    }

    public Student findById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Student[] filterByStatus(StudentStatus status) {
        Student[] result = new Student[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getStatus() == status) {
                result[idx++] = students[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public Student[] filterByYear(int year) {
        Student[] result = new Student[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getYear() == year) {
                result[idx++] = students[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public Student[] searchByNameOrEmail(String query) {
        String q = query.toLowerCase();
        Student[] result = new Student[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getFullName().toLowerCase().contains(q)
                    || students[i].getEmail().toLowerCase().contains(q)) {
                result[idx++] = students[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }
}
