package university.entities;

import university.enums.TeacherPosition;

public class Teacher extends Person {

    private TeacherPosition position;

    public Teacher(int id, String fullName, String email, TeacherPosition position) {
        super(id, fullName, email);
        setPosition(position);
    }

    public TeacherPosition getPosition() {
        return position;
    }

    public void setPosition(TeacherPosition position) {
        if (position == null) {
            throw new IllegalArgumentException("посада викладача не може бути порожньою");
        }
        this.position = position;
    }

    @Override
    public String getRoleInfo() {
        return "Викладач, посада " + position;
    }

    @Override
    public String toString() {
        return String.format("Teacher{id=%d, ПІБ='%s', email='%s', посада=%s}",
                getId(), getFullName(), getEmail(), position);
    }
}
