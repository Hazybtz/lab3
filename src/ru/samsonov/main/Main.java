package ru.samsonov.main;

import ru.samsonov.geometry.*;
import ru.samsonov.student.Student;
import ru.samsonov.phonebook.PhoneBook;

public class Main {

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ (9 вариант)===");
            System.out.println("1. Задача 1 (9)");
            System.out.println("2. Задача 2 (3)");
            System.out.println("3. Задача 3 (5)");
            System.out.println("4. Задача 4 (4) + Задача 5 (3)");
            System.out.println("5. Задача 6 (2) + Задача 8 (4)");
            System.out.println("6. Задача 7 (3)");
            System.out.println("0. Выход");

            int choice = CheckInput.getInt("Выберите задачу: ");

            switch (choice) {
                case 1:
                    demoStudent();
                    break;
                case 2:
                    // Демонстрация телефонного справочника
                    demoPhoneBook();
                    break;
                case 3:
                    // Демонстрация трехмерной точки
                    demoPoint3d();
                    break;
                case 4:
                    // Демонстрация фигур и общей площади
                    demoGeometry();
                    break;
                case 5:
                    // Демонстрация клонирования точки и сравнения
                    demoPointClone();
                    break;
                case 6:
                    // Демонстрация возведения в степень из командной строки
                    if (args.length >= 2) {
                        double result = PowerCalculator.power(args[0], args[1]);
                        if (!Double.isNaN(result)) {
                            System.out.println(result);
                        }
                    } else {
                        System.out.println("\nДля возведения в степень передайте два аргумента командной строки");
                    }
                    break;
                case 0:
                    System.out.println("Выход...");
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    private static void demoStudent() {
        System.out.println("\n=== Оценки от 2 до 5 ===");

        // Ввод имени студента
        String name = CheckInput.getString("Введите имя студента: ");

        // Создание студента
        Student student = new Student(name);
        System.out.println("Создан студент: \n" + student);

        // Ввод количества оценок
        int gradeCount = CheckInput.getInt("\nСколько оценок хотите добавить? ");

        // Ввод оценок
        for (int i = 0; i < gradeCount; i++) {
            while (true) {
                try {
                    int grade = CheckInput.getInt("Введите оценку " + (i + 1) + " (2-5): ");

                    // Пытаемся добавить оценку
                    student.addGrade(grade);
                    break;

                } catch (IllegalArgumentException e) {
                    // Ошибка от Student.addGrade()
                    System.out.println("❌ " + e.getMessage());
                    System.out.println("Попробуйте снова.");
                }
            }
        }
        System.out.println(student);
    }

    private static void demoPhoneBook() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ РАБОТЫ ===");

        PhoneBook book = new PhoneBook();
        {
            // Добавление контактов
            book.add("89001112233", "Анна");
            book.add("89002223344", "Борис");
            book.add("89003334455", "Виктор");
            System.out.println(book);

            // Поиск телефона
            System.out.println("\nПоиск телефона по имени (Борис):");
            String phone = book.getPhone("Борис");
            System.out.println("Телефон Бориса: " + phone);

            // Изменение телефона
            System.out.println("\nИзменение телефона:");
            String oldPhone = book.add("89009998877", "Анна");
            System.out.println("Старый телефон Анны: " + oldPhone);
            System.out.println("Новый телефон Анны: " + book.getPhone("Анна"));

            // Поиск по префиксу
            String[] namesWithV = book.findNamesByPrefix("В");
            System.out.println("\nИмена начинающиеся на 'В': " + java.util.Arrays.toString(namesWithV));

            // Удаление контакта
            book.remove("Борис");
            System.out.println("\nСправочник после удаления Бориса:");
            System.out.println(book);

            // Количество контактов
            System.out.println("Количество контактов: " + book.size());

            // Получение всех данных в виде массивов
            System.out.println("Все пары: " + java.util.Arrays.toString(book.getPairs()));
            System.out.println("Все телефоны: " + java.util.Arrays.toString(book.getPhones()));
            System.out.println("Все имена: " + java.util.Arrays.toString(book.getNames()));

            // Очистка справочника
            book.clear();
            System.out.println("\nСправочник очищен!");
        } // удаляем все переменные

        while (true) {
            System.out.println("\n--- Меню справочника ---");
            System.out.println("1. Добавить контакт");
            System.out.println("2. Найти телефон по имени");
            System.out.println("3. Удалить контакт");
            System.out.println("4. Поиск имен по префиксу");
            System.out.println("5. Показать все контакты (строка)");
            System.out.println("6. Показать массивы всех данных");
            System.out.println("7. Показать количество контактов");
            System.out.println("0. Вернуться в главное меню");

            int choice = CheckInput.getInt("Ваш выбор: ");

            switch (choice) {
                case 1:
                    String name = CheckInput.getString("Введите имя: ");
                    String phone = CheckInput.getString("Введите телефон: ");
                    String oldPhone = book.add(phone, name);
                    if (oldPhone != null) {
                        System.out.println("Контакт обновлен. Старый телефон: " + oldPhone);
                    } else {
                        System.out.println("Контакт добавлен");
                    }
                    break;

                case 2:
                    String searchName = CheckInput.getString("Введите имя для поиска: ");
                    String foundPhone = book.getPhone(searchName);
                    if (foundPhone != null) {
                        System.out.println("Телефон: " + foundPhone);
                    } else {
                        System.out.println("Контакт не найден");
                    }
                    break;

                case 3:
                    String removeName = CheckInput.getString("Введите имя для удаления: ");
                    if (book.containsName(removeName)) {
                        book.remove(removeName);
                        System.out.println("Контакт удален");
                    } else {
                        System.out.println("Контакт не найден");
                    }
                    break;

                case 4:
                    String prefix = CheckInput.getString("Введите префикс для поиска: ");
                    String[] names = book.findNamesByPrefix(prefix);
                    if (names.length > 0) {
                        System.out.println("Найденные имена: " + java.util.Arrays.toString(names));
                    } else {
                        System.out.println("Имена не найдены");
                    }
                    break;
                case 5:
                    System.out.println(book);
                    break;
                case 6:
                    System.out.println("Все пары: " + java.util.Arrays.toString(book.getPairs()));
                    System.out.println("Все телефоны: " + java.util.Arrays.toString(book.getPhones()));
                    System.out.println("Все имена: " + java.util.Arrays.toString(book.getNames()));
                    break;
                case 7:
                    System.out.println("Количество контактов: " + book.size());
                    break;
                case 0:
                    return;

                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void demoPoint3d() {
        System.out.println("\n=== ТРЕХМЕРНАЯ ТОЧКА ===\n");

        double x = CheckInput.getDouble("Введите X координату: ");
        double y = CheckInput.getDouble("Введите Y координату: ");
        double z = CheckInput.getDouble("Введите Z координату: ");

        Point point3d = new Point3D(x, y, z);
        System.out.println("\nТочка 3D: " + point3d);
    }

    private static void demoGeometry() {
        System.out.println("\n=== РАСЧЕТ ОБЩЕЙ ПЛОЩАДИ ===");

        int shapeCount = CheckInput.getInt("Сколько фигур хотите создать? ");
        Shape[] shapes = new Shape[shapeCount];

        for (int i = 0; i < shapeCount; i++) {
            System.out.println("\nФигура " + (i + 1) + ":");
            System.out.println("1. Круг");
            System.out.println("2. Квадрат");
            System.out.println("3. Прямоугольник");
            System.out.println("4. Треугольник");

            int choice = CheckInput.getInt("Выберите тип фигуры: ");

            switch (choice) {
                case 1: {
                    System.out.println("\n--- СОЗДАНИЕ КРУГА ---");
                    double x = CheckInput.getDouble("Введите X координату центра: ");
                    double y = CheckInput.getDouble("Введите Y координату центра: ");
                    double radius = CheckInput.getDouble("Введите радиус: ");

                    try {
                        Circle circle = new Circle(new Point(x, y), radius);
                        System.out.println("Создан круг: " + circle);
                        System.out.println("Площадь круга: " + circle.area());

                        // Добавляем в массив фигур
                        shapes[i] = circle;
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.println("\n--- СОЗДАНИЕ КВАДРАТА ---");
                    double x = CheckInput.getDouble("Введите X левого верхнего угла: ");
                    double y = CheckInput.getDouble("Введите Y левого верхнего угла: ");
                    double side = CheckInput.getDouble("Введите длину стороны: ");

                    try {
                        Square square = new Square(new Point(x, y), side);
                        System.out.println("Создан квадрат: " + square);
                        System.out.println("Площадь квадрата: " + square.area());

                        // Добавляем в массив фигур
                        shapes[i] = square;
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                }
                case 3: {
                    System.out.println("\n--- СОЗДАНИЕ ПРЯМОУГОЛЬНИКА ---");
                    double x = CheckInput.getDouble("Введите X левого верхнего угла: ");
                    double y = CheckInput.getDouble("Введите Y левого верхнего угла: ");
                    double width = CheckInput.getDouble("Введите ширину: ");
                    double height = CheckInput.getDouble("Введите высоту: ");

                    try {
                        Rectangle rectangle = new Rectangle(new Point(x, y), width, height);
                        System.out.println("Создан прямоугольник: " + rectangle);
                        System.out.println("Площадь прямоугольника: " + rectangle.area());

                        // Добавляем в массив фигур
                        shapes[i] = rectangle;
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                }
                case 4: {
                    System.out.println("\n--- СОЗДАНИЕ ТРЕУГОЛЬНИКА ---");
                    System.out.println("Введите координаты первой вершины:");
                    double x1 = CheckInput.getDouble("  X1: ");
                    double y1 = CheckInput.getDouble("  Y1: ");
                    System.out.println("Введите координаты второй вершины:");
                    double x2 = CheckInput.getDouble("  X2: ");
                    double y2 = CheckInput.getDouble("  Y2: ");
                    System.out.println("Введите координаты третьей вершины:");
                    double x3 = CheckInput.getDouble("  X3: ");
                    double y3 = CheckInput.getDouble("  Y3: ");

                    try {
                        Triangle triangle = new Triangle(
                                new Point(x1, y1),
                                new Point(x2, y2),
                                new Point(x3, y3)
                        );
                        System.out.println("Создан треугольник: " + triangle);
                        System.out.println("Площадь треугольника: " + triangle.area());

                        // Добавляем в массив фигур
                        shapes[i] = triangle;
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                    break;
                }
                case 0:
                    return;
                default:
                    System.out.println("Неверный тип, фигура не будет создана");
                    i--;
            }
        }
        double totalArea = AreaCalculator.totalArea(shapes);
        System.out.println("\nОбщая площадь всех фигур: " + totalArea);
    }

    private static void demoPointClone() {
        System.out.println("\n=== КЛОНИРОВАНИЕ И СРАВНЕНИЯ ТОЧКИ ===");

        double x = CheckInput.getDouble("Введите X координату: ");
        double y = CheckInput.getDouble("Введите Y координату: ");

        // Клонируем точку
        Point original = new Point(x, y);
        Point cloned = original.clone();

        System.out.println("Оригинальная точка: " + original);
        System.out.println("Клонированная точка: " + cloned);
        System.out.println("Это один и тот же объект? " + (original == cloned));

        // сравниваем точки по значению
        System.out.println("Объекты равны по значению? " + original.equals(cloned));

        // Изменяем клон и проверяем, что оригинал не изменился
        double newX = CheckInput.getDouble("Введите новое X для клона (для проверки независимости): ");
        cloned.setX(newX);

        System.out.println("После изменения клона:");
        System.out.println("Оригинал: " + original);
        System.out.println("Клон: " + cloned);

        if (original.getX() != newX) {
            System.out.println("✓ Оригинал не изменился - объекты независимы!");
        }
    }
}
