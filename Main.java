import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final List<Student> students;

    public Main() {
        students = new ArrayList<>();
    }

    public void add(Student student) {
        students.add(student);
        System.out.println("Студент добавлен: " + student);
    }

    public void remove(String name) {
        boolean removed = students.removeIf(student -> student.name.equals(name));
        if (removed) {
            System.out.println("Студент с именем " + name + " удалён.");
        } else {
            System.out.println("Студент с именем " + name + " не найден.");
        }
    }

    public void find(String name) {
        for (Student student : students) {
            if (student.name.equals(name)) {
                System.out.println("Найден студент: " + student);
                return;
            }
        }
        System.out.println("Студент с именем " + name + " не найден.");
    }

    public double AverageGrade() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student student : students) {
            total += student.grade;
        }
        return total / students.size();
    }

    public void AllStudents() {
        if (students.isEmpty()) {
            System.out.println("Список студентов пуст.");
            return;
        }
        System.out.println("Список студентов:");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main management = new Main();

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента");
            System.out.println("3. Найти студента");
            System.out.println("4. Вычислить средний балл");
            System.out.println("5. Список студентов");
            System.out.println("6. Выйти");

            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Введите имя студента: ");
                    String name = scanner.nextLine();
                    System.out.print("Введите возраст студента: ");
                    int age = scanner.nextInt();
                    System.out.print("Введите балл студента: ");
                    double grade = scanner.nextDouble();
                    management.add(new Student(name, age, grade));
                    break;
                case 2:
                    System.out.print("Введите имя студента для удаления: ");
                    String nameToRemove = scanner.nextLine();
                    management.remove(nameToRemove);
                    break;
                case 3:
                    System.out.print("Введите имя студента для поиска: ");
                    String nameToFind = scanner.nextLine();
                    management.find(nameToFind);
                    break;
                case 4:
                    double average = management.AverageGrade();
                    System.out.println("Средний балл всех студентов: " + average);
                    break;
                case 5:
                    management.AllStudents();
                    break;
                case 6:
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Некорректный выбор. Попробуйте снова.");
            }
        }
    }

    private static class Student {
        String name;
        int age;
        double grade;

        public Student(String name, int age, double grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "Имя: " + name + ", Возраст: " + age + ", Балл: " + grade;
        }
    }
}