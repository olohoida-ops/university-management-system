package university.entities;

import java.util.Objects;

/**
 * Базовий клас для Student і Teacher. Інкапсулює спільні поля: id, ПІБ, email.
 */
public abstract class Person {

    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-zA-Z]{2,}$";

    private final int id;
    private String fullName;
    private String email;

    protected Person(int id, String fullName, String email) {
        this.id = id;
        setFullName(fullName);
        setEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("ПІБ не може бути порожнім");
        }
        this.fullName = fullName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.trim().matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("неправильний формат email: " + email);
        }
        this.email = email.trim();
    }

    /**
     * Коротка інформація про роль особи (реалізується у нащадках).
     */
    public abstract String getRoleInfo();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
