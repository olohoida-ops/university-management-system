package university.services;

import university.entities.Course;
import university.entities.Teacher;

import java.util.Arrays;

public class CourseService {

    private Course[] courses;
    private int count;
    private int nextId;

    public CourseService() {
        courses = new Course[8];
        count = 0;
        nextId = 1;
    }

    private void ensureCapacity() {
        if (count == courses.length) {
            courses = Arrays.copyOf(courses, courses.length * 2);
        }
    }

    public Course addCourse(String name, int credits, Teacher teacher) {
        ensureCapacity();
        Course c = new Course(nextId, name, credits, teacher);
        courses[count++] = c;
        nextId++;
        return c;
    }

    public Course[] getAll() {
        return Arrays.copyOf(courses, count);
    }

    public Course findById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Course[] filterByTeacher(int teacherId) {
        Course[] result = new Course[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTeacher() != null && courses[i].getTeacher().getId() == teacherId) {
                result[idx++] = courses[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }

    public Course[] filterByCredits(int credits) {
        Course[] result = new Course[count];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredits() == credits) {
                result[idx++] = courses[i];
            }
        }
        return Arrays.copyOf(result, idx);
    }
}
