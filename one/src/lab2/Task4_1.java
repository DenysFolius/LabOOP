package lab2;

import java.util.Scanner;

// Варіант 16

public class Task4_1 {
    public static void run(Scanner scan) {
        System.out.println("Введіть значення x:");
        
        // Перевіряємо, чи введено число, щоб уникнути помилок
        if (scan.hasNextDouble()) {
            double x = scan.nextDouble();
            double f;

            if (x < 0) {
                // (e^x + e^-x) / 2
                f = (Math.exp(x) + Math.exp(-x)) / 2.0; 
                
            } else if (x >= 0 && x <= 1) {
                // cos^2(x) + 2 * sin(cbrt(x + 1))
                f = Math.pow(Math.cos(x), 2) + 2 * Math.sin(Math.cbrt(x + 1));
            } else {
                // sqrt(|cos((x - 1)^3)|)
                f = Math.sqrt(Math.abs(Math.cos(Math.pow(x - 1, 3))));
            }

            System.out.printf("Значення f(x) = %.4f\n", f);
        } else {
            System.out.println("Помилка: введено не число.");
        }
    }
}