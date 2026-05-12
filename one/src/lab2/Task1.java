package lab2;

import java.util.Scanner;

public class Task1 {
    // Змінили назву методу та додали Scanner як параметр
    public static void run(Scanner scan) {
        // Рядок створення Scanner видалено, бо scan вже є!
        
        System.out.println("Введіть коефіцієнти a, b та c:");
        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();

        if (a == 0) {
            System.out.println("Коефіцієнт 'a' не може дорівнювати 0 для квадратного рівняння.");
            return;
        }

        double d = Math.pow(b, 2) - 4 * a * c;

        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.printf("Рівняння має два корені: x1 = %.2f, x2 = %.2f\n", x1, x2);
        } else if (d == 0) {
            double x = -b / (2 * a);
            System.out.printf("Рівняння має один корінь: x = %.2f\n", x);
        } else {
            System.out.println("Рівняння не має дійсних коренів (дискримінант < 0).");
        }
    }
}