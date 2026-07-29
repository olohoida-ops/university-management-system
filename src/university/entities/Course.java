package university.entities;

import java.util.Objects;

public class Course {

    private final int id;
    private String name;
    private int credits;
    private Teacher teacher; // може бути null, якщо викладач ще не призначений

    public Course(int id, String name, int credits, Teacher teacher) {
        this.id = id;
        setName(name);
        setCredits(credits);
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("назва курсу не може бути порожньою");
        }
        this.name = name.trim();
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("кількість кредитів має бути більшою за 0");
        }
        this.credits = credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return id == course.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        String teacherName = teacher != null ? teacher.getFullName() : "не призначено";
        return String.format("Course{id=%d, назва='%s', кредити=%d, викладач=%s}",
                id, name, credits, teacherName);
    }
}
