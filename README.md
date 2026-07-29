# Система управління університетом (University Management System)

Консольний Java-застосунок (CLI) для роботи зі студентами, викладачами, курсами та зарахуваннями на курси. Фінальний проєкт курсу з Java/ООП.

## Функціональність

* **Студенти**: CRUD, зміна статусу (`ACTIVE`, `ON\_LEAVE`, `EXPELLED`, `GRADUATED`), фільтр за статусом/роком навчання, сортування за ПІБ (bubble sort).
* **Викладачі**: CRUD, посада через enum (`ASSISTANT`, `LECTURER`, `PROFESSOR`).
* **Курси**: CRUD, фільтр за викладачем і кількістю кредитів.
* **Зарахування**: створення (студент + курс + семестр), виставлення оцінки (enum `Grade`: `A, B, C, D, F, NA`), позначення оплати, перегляд зарахувань студента з GPA, транскрипт.
* **Звіти / Пошук**: пошук студента за частиною ПІБ або email, список неоплачених курсів, середній GPA по курсу/семестру, топ-N студентів за GPA.
* Обробка помилок через `IllegalArgumentException` з дружніми повідомленнями в консолі.

## Структура проєкту

```
src/university/
 ├── Main.java                 // головний клас з консольним меню
 ├── entities/
 │    ├── Person.java          // абстрактний батьківський клас
 │    ├── Student.java
 │    ├── Teacher.java
 │    ├── Course.java
 │    └── Enrollment.java      // реалізує інтерфейс Payable
 ├── enums/
 │    ├── Grade.java
 │    ├── StudentStatus.java
 │    └── TeacherPosition.java
 ├── interfaces/
 │    └── Payable.java
 ├── services/
 │    ├── StudentService.java
 │    ├── TeacherService.java
 │    ├── CourseService.java
 │    └── EnrollmentService.java
 └── util/
      └── GPAUtils.java        // обчислення GPA, bubble sort, топ-N
```

Дані зберігаються в пам'яті у масивах з динамічним розширенням (без `ArrayList`).

## ООП-принципи, використані в проєкті

* **Наслідування**: `Student` і `Teacher` успадковують `Person`.
* **Інкапсуляція**: усі поля приватні, доступ через геттери/сеттери з валідацією.
* **Інтерфейс**: `Payable` реалізовано в `Enrollment`.
* **Enum**: `StudentStatus`, `TeacherPosition`, `Grade` (з полем `points` для GPA).
* **Поліморфізм**: абстрактний метод `getRoleInfo()` у `Person`, перевизначений у нащадках.
* `equals()`/`hashCode()`/`toString()` перевизначені в сутностях.

## Як зкомпілювати та запустити

Потрібна встановлена JDK (11+).

```bash
cd university-management-system
javac -d out $(find src -name "\*.java")
java -cp out university.Main
```

Або на Windows (PowerShell):

```powershell
cd university-management-system
Get-ChildItem -Recurse -Filter \*.java src | ForEach-Object { $\_.FullName } > sources.txt
javac -d out "@sources.txt"
java -cp out university.Main
```

При запуску програма одразу створює тестові дані (2 викладачі, 2 курси, 2 студенти, кілька зарахувань), щоб одразу можна було перевірити всі пункти меню.

## Головне меню

```
1. Студенти
2. Викладачі
3. Курси
4. Зарахування
5. Звіти / Пошук
0. Вихід
```

## Обробка помилок

Некоректний ввід (порожнє ПІБ, неправильний email, рік < 1, від'ємні кредити тощо) призводить до `IllegalArgumentException`, яке перехоплюється в `Main` і виводиться користувачу у форматі `Помилка: ...`. Нечислові дані там, де очікується число, повторно запитуються без падіння програми.

## Автор

Логойда Олександр

