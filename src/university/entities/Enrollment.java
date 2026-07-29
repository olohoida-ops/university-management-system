package university.entities;

import university.enums.Grade;
import university.interfaces.Payable;

/**
 * Зв'язує студента і курс: оцінка та статус оплати.
 */
public class Enrollment implements Payable {

    private final int id;
    private final int studentId;
    private final int courseId;
    private String semester;
    private Grade grade;
    private boolean paid;

    public Enrollment(int id, int studentId, int courseId, String semester) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        setSemester(semester);
        this.grade = Grade.NA;
        this.paid = false;
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        if (semester == null || semester.trim().isEmpty()) {
            throw new IllegalArgumentException("семестр не може бути порожнім");
        }
        this.semester = semester.trim();
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        if (grade == null) {
            throw new IllegalArgumentException("оцінка не може бути порожньою");
        }
        this.grade = grade;
    }

    @Override
    public boolean isPaid() {
        return paid;
    }

    @Override
    public void pay() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return String.format("Enrollment{id=%d, studentId=%d, courseId=%d, семестр=%s, оцінка=%s, оплачено=%s}",
                id, studentId, courseId, semester, grade, paid ? "так" : "ні");
    }
}
