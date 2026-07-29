package university.services;

import university.entities.Teacher;
import university.enums.TeacherPosition;

import java.util.Arrays;

public class TeacherService {

    private Teacher[] teachers;
    private int count;
    private int nextId;

    public TeacherService() {
        teachers = new Teacher[8];
        count = 0;
        nextId = 1;
    }

    private void ensureCapacity() {
        if (count == teachers.length) {
            teachers = Arrays.copyOf(teachers, teachers.length * 2);
        }
    }

    public Teacher addTeacher(String fullName, String email, TeacherPosition position) {
        ensureCapacity();
        Teacher t = new Teacher(nextId, fullName, email, position);
        teachers[count++] = t;
        nextId++;
        return t;
    }

    public Teacher[] getAll() {
        return Arrays.copyOf(teachers, count);
    }

    public Teacher findById(int id) {
        for (int i = 0; i < count; i++) {
            if (teachers[i].getId() == id) {
                return teachers[i];
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < count; i++) {
            if (teachers[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    teachers[j] = teachers[j + 1];
                }
                teachers[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
}
