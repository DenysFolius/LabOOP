package lab1;

import java.util.List;

public class Task3 {
    
    record User(int id, int age, String name, String surname, double weight, double height) {}

    public static void main(String[] args) {
        List<User> users = List.of(
            new User(1, 20, "Олег", "Петров", 75.5, 180.0),
            new User(2, 25, "Анна", "Сидоренко", 60.0, 165.5),
            new User(3, 30, "Іван", "Іванов", 85.2, 185.0),
            new User(4, 22, "Марія", "Коваль", 55.4, 160.0),
            new User(5, 28, "Максим", "Бондар", 90.1, 190.2),
            new User(6, 35, "Олена", "Ткаченко", 68.3, 170.0),
            new User(7, 40, "Дмитро", "Швець", 95.0, 182.4),
            new User(8, 19, "Юлія", "Лисенко", 52.8, 168.0),
            new User(9, 31, "Сергій", "Кравченко", 82.5, 178.5),
            new User(10, 26, "Вікторія", "Мельник", 58.2, 163.0)
        );

        long totalAge = users.stream().mapToInt(User::age).sum();
        double totalWeight = users.stream().mapToDouble(User::weight).sum();
        double totalHeight = users.stream().mapToDouble(User::height).sum();

        System.out.println("--- Завдання 3: Користувачі ---");
        System.out.printf("Сумарний вік: %d років%n", totalAge);
        System.out.printf("Загальна вага: %.2f кг%n", totalWeight);
        System.out.printf("Загальний зріст: %.2f см%n", totalHeight);
    }
}