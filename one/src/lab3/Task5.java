package lab3;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Введіть нижню межу діапазону значень y: ");
        double lower = scan.nextDouble();
        System.out.print("Введіть верхню межу діапазону значень y: ");
        double upper = scan.nextDouble();

        // Параметри для 8 варіанту 
        double start = 1.0, end = 3.0, step = 0.1;
        int countFor = 0, countWhile = 0;

        System.out.println("\n--- Результати (Цикл for) ---");
        for (double x = start; x <= end + step/2; x += step) {
            double y = Math.sqrt(x + 1) + Math.sqrt(x); // Функція 8 варіанту
            System.out.printf("x: %.1f | y: %.4f\n", x, y);
            if (y >= lower && y <= upper) countFor++;
        }

        System.out.println("\n--- Результати (Цикл while) ---");
        double x = start;
        while (x <= end + step/2) {
            double y = Math.sqrt(x + 1) + Math.sqrt(x);
            if (y >= lower && y <= upper) countWhile++;
            x += step;
        }

        // Тепер використовуємо обидві змінні, щоб прибрати попередження
        System.out.println("\n--- Підсумок ---");
        if (countFor > 0) {
            System.out.println("Кількість значень (через for): " + countFor);
            System.out.println("Кількість значень (через while): " + countWhile);
        } else {
            System.out.println("Значення у заданому діапазоні відсутні.");
        }

        scan.close();
    }
}