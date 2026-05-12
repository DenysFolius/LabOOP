import lab8.Task1;
import lab8.Task2;

public class App {
    public static void main(String[] args) {
        // Перевірка наявності параметрів командного рядка 
        if (args.length < 3) {
            System.out.println("Помилка: Недостатньо параметрів!");
            System.out.println("Використання: java App <ім'я_файлу> <мінімум> <максимум>");
            return;
        }

        String fileName = args[0];
        int minRange, maxRange;

        try {
            minRange = Integer.parseInt(args[1]);
            maxRange = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: Параметри діапазону мають бути цілими числами.");
            return;
        }

        // Кількість випадкових чисел для генерації
        int countOfNumbers = 15; 

        System.out.println("--- ЗАПУСК ЗАВДАННЯ 1 ---");
        Task1.execute(fileName, minRange, maxRange, countOfNumbers);

        System.out.println("\n--- ЗАПУСК ЗАВДАННЯ 2 ---");
        Task2.execute(fileName);
    }
}