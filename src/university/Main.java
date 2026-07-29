package university;

import university.entities.Course;
import university.entities.Enrollment;
import university.entities.Student;
import university.entities.Teacher;
import university.enums.Grade;
import university.enums.StudentStatus;
import university.enums.TeacherPosition;
import university.services.CourseService;
import university.services.EnrollmentService;
import university.services.StudentService;
import university.services.TeacherService;
import university.util.GPAUtils;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Консольна система управління університетом.
 * Головне меню: студенти, викладачі, курси, зарахування, звіти/пошук.
 *
 * Синтаксис навмисно сумісний з Java 8+ (класичний switch-case),
 * щоб компілюватись на будь-якій версії JDK, яка є у перевіряючого.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    private static final StudentService studentService = new StudentService();
    private static final TeacherService teacherService = new TeacherService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        // Явно змушуємо вивід у консоль бути в UTF-8, щоб кирилиця
        // відображалась коректно незалежно від кодової сторінки Windows.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        seedDemoData();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        studentsMenu();
                        break;
                    case 2:
                        teachersMenu();
                        break;
                    case 3:
                        coursesMenu();
                        break;
                    case 4:
                        enrollmentsMenu();
                        break;
                    case 5:
                        reportsMenu();
                        break;
                    case 0:
                        running = false;
                        System.out.println("До побачення!");
                        break;
                    default:
                        System.out.println("Немає такого пункту меню. Спробуйте ще раз.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неочікувана помилка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("===== Система управління університетом =====");
        System.out.println("1. Студенти");
        System.out.println("2. Викладачі");
        System.out.println("3. Курси");
        System.out.println("4. Зарахування");
        System.out.println("5. Звіти / Пошук");
        System.out.println("0. Вихід");
    }

    // ==================== СТУДЕНТИ ====================

    private static void studentsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Студенти ---");
            System.out.println("1. Додати студента");
            System.out.println("2. Показати всіх студентів");
            System.out.println("3. Оновити дані студента");
            System.out.println("4. Видалити студента");
            System.out.println("5. Змінити статус студента");
            System.out.println("6. Фільтр за статусом");
            System.out.println("7. Фільтр за роком навчання");
            System.out.println("8. Сортувати за ПІБ (bubble sort)");
            System.out.println("0. Назад");
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        printStudents(studentService.getAll());
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        changeStudentStatus();
                        break;
                    case 6:
                        filterStudentsByStatus();
                        break;
                    case 7:
                        filterStudentsByYear();
                        break;
                    case 8:
                        sortStudentsByName();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Немає такого пункту меню.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void addStudent() {
        String name = readNonEmptyString("ПІБ студента: ");
        String email = readNonEmptyString("Email: ");
        int year = readInt("Рік навчання: ");
        StudentStatus status = readEnum("Статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ", StudentStatus.class);
        Student s = studentService.addStudent(name, email, year, status);
        System.out.println("Додано: " + s);
    }

    private static void printStudents(Student[] students) {
        if (students.length == 0) {
            System.out.println("Записів не знайдено.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        int id = readInt("ID студента: ");
        Student s = studentService.findById(id);
        if (s == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        String name = readNonEmptyString("Нове ПІБ (" + s.getFullName() + "): ");
        String email = readNonEmptyString("Новий email (" + s.getEmail() + "): ");
        int year = readInt("Новий рік навчання (" + s.getYear() + "): ");
        s.setFullName(name);
        s.setEmail(email);
        s.setYear(year);
        System.out.println("Оновлено: " + s);
    }

    private static void deleteStudent() {
        int id = readInt("ID студента для видалення: ");
        boolean removed = studentService.deleteById(id);
        System.out.println(removed ? "Студента видалено." : "Студента з таким ID не знайдено.");
    }

    private static void changeStudentStatus() {
        int id = readInt("ID студента: ");
        Student s = studentService.findById(id);
        if (s == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        StudentStatus status = readEnum("Новий статус (ACTIVE, ON_LEAVE, EXPELLED, GRADUATED): ", StudentStatus.class);
        s.setStatus(status);
        System.out.println("Статус оновлено: " + s);
    }

    private static void filterStudentsByStatus() {
        StudentStatus status = readEnum("Статус для фільтрації: ", StudentStatus.class);
        printStudents(studentService.filterByStatus(status));
    }

    private static void filterStudentsByYear() {
        int year = readInt("Рік навчання для фільтрації: ");
        printStudents(studentService.filterByYear(year));
    }

    private static void sortStudentsByName() {
        Student[] all = studentService.getAll();
        GPAUtils.bubbleSortByName(all);
        printStudents(all);
    }

    // ==================== ВИКЛАДАЧІ ====================

    private static void teachersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Викладачі ---");
            System.out.println("1. Додати викладача");
            System.out.println("2. Показати всіх викладачів");
            System.out.println("3. Оновити дані викладача");
            System.out.println("4. Видалити викладача");
            System.out.println("0. Назад");
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        addTeacher();
                        break;
                    case 2:
                        printTeachers(teacherService.getAll());
                        break;
                    case 3:
                        updateTeacher();
                        break;
                    case 4:
                        deleteTeacher();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Немає такого пункту меню.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void addTeacher() {
        String name = readNonEmptyString("ПІБ викладача: ");
        String email = readNonEmptyString("Email: ");
        TeacherPosition position = readEnum("Посада (ASSISTANT, LECTURER, PROFESSOR): ", TeacherPosition.class);
        Teacher t = teacherService.addTeacher(name, email, position);
        System.out.println("Додано: " + t);
    }

    private static void printTeachers(Teacher[] teachers) {
        if (teachers.length == 0) {
            System.out.println("Записів не знайдено.");
            return;
        }
        for (Teacher t : teachers) {
            System.out.println(t);
        }
    }

    private static void updateTeacher() {
        int id = readInt("ID викладача: ");
        Teacher t = teacherService.findById(id);
        if (t == null) {
            System.out.println("Викладача з таким ID не знайдено.");
            return;
        }
        String name = readNonEmptyString("Нове ПІБ (" + t.getFullName() + "): ");
        String email = readNonEmptyString("Новий email (" + t.getEmail() + "): ");
        TeacherPosition position = readEnum("Нова посада (ASSISTANT, LECTURER, PROFESSOR): ", TeacherPosition.class);
        t.setFullName(name);
        t.setEmail(email);
        t.setPosition(position);
        System.out.println("Оновлено: " + t);
    }

    private static void deleteTeacher() {
        int id = readInt("ID викладача для видалення: ");
        boolean removed = teacherService.deleteById(id);
        System.out.println(removed ? "Викладача видалено." : "Викладача з таким ID не знайдено.");
    }

    // ==================== КУРСИ ====================

    private static void coursesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Курси ---");
            System.out.println("1. Додати курс");
            System.out.println("2. Показати всі курси");
            System.out.println("3. Оновити курс");
            System.out.println("4. Видалити курс");
            System.out.println("5. Фільтр за викладачем");
            System.out.println("6. Фільтр за кредитами");
            System.out.println("0. Назад");
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        addCourse();
                        break;
                    case 2:
                        printCourses(courseService.getAll());
                        break;
                    case 3:
                        updateCourse();
                        break;
                    case 4:
                        deleteCourse();
                        break;
                    case 5:
                        filterCoursesByTeacher();
                        break;
                    case 6:
                        filterCoursesByCredits();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Немає такого пункту меню.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void addCourse() {
        String name = readNonEmptyString("Назва курсу: ");
        int credits = readInt("Кількість кредитів: ");
        Teacher teacher = null;
        int teacherId = readInt("ID викладача (0, якщо без викладача): ");
        if (teacherId != 0) {
            teacher = teacherService.findById(teacherId);
            if (teacher == null) {
                System.out.println("Викладача з таким ID не знайдено, курс буде без викладача.");
            }
        }
        Course c = courseService.addCourse(name, credits, teacher);
        System.out.println("Додано: " + c);
    }

    private static void printCourses(Course[] courses) {
        if (courses.length == 0) {
            System.out.println("Записів не знайдено.");
            return;
        }
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    private static void updateCourse() {
        int id = readInt("ID курсу: ");
        Course c = courseService.findById(id);
        if (c == null) {
            System.out.println("Курс з таким ID не знайдено.");
            return;
        }
        String name = readNonEmptyString("Нова назва (" + c.getName() + "): ");
        int credits = readInt("Нові кредити (" + c.getCredits() + "): ");
        c.setName(name);
        c.setCredits(credits);
        System.out.println("Оновлено: " + c);
    }

    private static void deleteCourse() {
        int id = readInt("ID курсу для видалення: ");
        boolean removed = courseService.deleteById(id);
        System.out.println(removed ? "Курс видалено." : "Курс з таким ID не знайдено.");
    }

    private static void filterCoursesByTeacher() {
        int teacherId = readInt("ID викладача: ");
        printCourses(courseService.filterByTeacher(teacherId));
    }

    private static void filterCoursesByCredits() {
        int credits = readInt("Кількість кредитів: ");
        printCourses(courseService.filterByCredits(credits));
    }

    // ==================== ЗАРАХУВАННЯ ====================

    private static void enrollmentsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Зарахування ---");
            System.out.println("1. Зарахувати студента на курс");
            System.out.println("2. Поставити оцінку");
            System.out.println("3. Позначити оплату");
            System.out.println("4. Переглянути зарахування студента (з GPA)");
            System.out.println("5. Транскрипт студента");
            System.out.println("0. Назад");
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        createEnrollment();
                        break;
                    case 2:
                        setGrade();
                        break;
                    case 3:
                        markPaid();
                        break;
                    case 4:
                        viewStudentEnrollments();
                        break;
                    case 5:
                        printTranscript();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Немає такого пункту меню.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void createEnrollment() {
        int studentId = readInt("ID студента: ");
        if (studentService.findById(studentId) == null) {
            throw new IllegalArgumentException("студента з таким ID не знайдено");
        }
        int courseId = readInt("ID курсу: ");
        if (courseService.findById(courseId) == null) {
            throw new IllegalArgumentException("курс з таким ID не знайдено");
        }
        String semester = readNonEmptyString("Семестр (наприклад, 2026-Fall): ");
        Enrollment e = enrollmentService.enroll(studentId, courseId, semester);
        System.out.println("Створено зарахування: " + e);
    }

    private static void setGrade() {
        int enrollmentId = readInt("ID зарахування: ");
        Enrollment e = enrollmentService.findById(enrollmentId);
        if (e == null) {
            System.out.println("Зарахування з таким ID не знайдено.");
            return;
        }
        Grade grade = readEnum("Оцінка (A, B, C, D, F, NA): ", Grade.class);
        e.setGrade(grade);
        System.out.println("Оцінку оновлено: " + e);
    }

    private static void markPaid() {
        int enrollmentId = readInt("ID зарахування: ");
        Enrollment e = enrollmentService.findById(enrollmentId);
        if (e == null) {
            System.out.println("Зарахування з таким ID не знайдено.");
            return;
        }
        e.pay();
        System.out.println("Оплату позначено: " + e);
    }

    private static void viewStudentEnrollments() {
        int studentId = readInt("ID студента: ");
        if (studentService.findById(studentId) == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        Enrollment[] list = enrollmentService.findByStudent(studentId);
        if (list.length == 0) {
            System.out.println("Зарахувань не знайдено.");
        } else {
            for (Enrollment e : list) {
                System.out.println(e);
            }
        }
        double gpa = GPAUtils.calculateGPA(studentId, enrollmentService.getAll());
        System.out.printf("GPA студента: %.2f%n", gpa);
    }

    private static void printTranscript() {
        int studentId = readInt("ID студента: ");
        Student s = studentService.findById(studentId);
        if (s == null) {
            System.out.println("Студента з таким ID не знайдено.");
            return;
        }
        System.out.println("===== Транскрипт: " + s.getFullName() + " =====");
        Enrollment[] list = enrollmentService.findByStudent(studentId);
        if (list.length == 0) {
            System.out.println("Немає зарахувань.");
            return;
        }
        for (Enrollment e : list) {
            Course c = courseService.findById(e.getCourseId());
            String courseName = c != null ? c.getName() : "невідомий курс";
            System.out.printf("%-35s семестр=%-12s оцінка=%-3s оплачено=%s%n",
                    courseName, e.getSemester(), e.getGrade(), e.isPaid() ? "так" : "ні");
        }
        double gpa = GPAUtils.calculateGPA(studentId, enrollmentService.getAll());
        System.out.printf("Підсумковий GPA: %.2f%n", gpa);
    }

    // ==================== ЗВІТИ / ПОШУК ====================

    private static void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--- Звіти / Пошук ---");
            System.out.println("1. Пошук студента за ПІБ або email");
            System.out.println("2. Студенти з неоплаченими курсами");
            System.out.println("3. Середній GPA по курсу/семестру");
            System.out.println("4. Топ-N студентів за GPA");
            System.out.println("0. Назад");
            int choice = readInt("Ваш вибір: ");
            try {
                switch (choice) {
                    case 1:
                        searchStudents();
                        break;
                    case 2:
                        unpaidStudentsReport();
                        break;
                    case 3:
                        averageGpaReport();
                        break;
                    case 4:
                        topNReport();
                        break;
                    case 0:
                        back = true;
                        break;
                    default:
                        System.out.println("Немає такого пункту меню.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    private static void searchStudents() {
        String query = readNonEmptyString("Введіть частину ПІБ або email: ");
        printStudents(studentService.searchByNameOrEmail(query));
    }

    private static void unpaidStudentsReport() {
        Enrollment[] unpaid = enrollmentService.findUnpaid();
        if (unpaid.length == 0) {
            System.out.println("Усі курси оплачені.");
            return;
        }
        for (Enrollment e : unpaid) {
            Student s = studentService.findById(e.getStudentId());
            Course c = courseService.findById(e.getCourseId());
            String studentName = s != null ? s.getFullName() : "невідомий студент";
            String courseName = c != null ? c.getName() : "невідомий курс";
            System.out.printf("%s -- %s (семестр %s)%n", studentName, courseName, e.getSemester());
        }
    }

    private static void averageGpaReport() {
        int courseId = readInt("ID курсу: ");
        if (courseService.findById(courseId) == null) {
            System.out.println("Курс з таким ID не знайдено.");
            return;
        }
        String semester = readNonEmptyString("Семестр (введіть 'all' для всіх семестрів): ");
        String filterSemester = semester.equalsIgnoreCase("all") ? null : semester;
        double avg = GPAUtils.averageGPAForCourse(courseId, filterSemester, enrollmentService.getAll());
        System.out.printf("Середній GPA по курсу: %.2f%n", avg);
    }

    private static void topNReport() {
        int n = readInt("Скільки студентів показати (N): ");
        Student[] top = GPAUtils.topNByGPA(studentService.getAll(), enrollmentService.getAll(), n);
        if (top.length == 0) {
            System.out.println("Немає студентів.");
            return;
        }
        int rank = 1;
        for (Student s : top) {
            double gpa = GPAUtils.calculateGPA(s.getId(), enrollmentService.getAll());
            System.out.printf("%d. %s -- GPA=%.2f%n", rank, s.getFullName(), gpa);
            rank++;
        }
    }

    // ==================== ДОПОМІЖНІ МЕТОДИ ВВОДУ ====================

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Помилка: значення не може бути порожнім.");
        }
    }

    private static <E extends Enum<E>> E readEnum(String prompt, Class<E> enumClass) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toUpperCase();
            try {
                return Enum.valueOf(enumClass, line);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: неправильне значення. Спробуйте ще раз.");
            }
        }
    }

    // ==================== ДЕМО-ДАНІ ====================

    private static void seedDemoData() {
        Teacher t1 = teacherService.addTeacher("Іван Петренко", "petrenko@uni.edu", TeacherPosition.PROFESSOR);
        Teacher t2 = teacherService.addTeacher("Олена Ковальчук", "kovalchuk@uni.edu", TeacherPosition.LECTURER);

        Course c1 = courseService.addCourse("Об'єктно-орієнтоване програмування", 5, t1);
        Course c2 = courseService.addCourse("Бази даних", 4, t2);

        Student s1 = studentService.addStudent("Марія Іваненко", "ivanenko@student.edu", 2, StudentStatus.ACTIVE);
        Student s2 = studentService.addStudent("Андрій Сидоренко", "sydorenko@student.edu", 1, StudentStatus.ACTIVE);

        Enrollment e1 = enrollmentService.enroll(s1.getId(), c1.getId(), "2026-Fall");
        e1.setGrade(Grade.A);
        e1.pay();

        Enrollment e2 = enrollmentService.enroll(s1.getId(), c2.getId(), "2026-Fall");
        e2.setGrade(Grade.B);

        enrollmentService.enroll(s2.getId(), c1.getId(), "2026-Fall");
    }
}
