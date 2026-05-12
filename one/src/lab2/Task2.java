package lab2;

import java.util.Scanner;

public class Task2 {
    public static void run(Scanner scan) {
        System.out.println("Введіть координату x:");
        double x = scan.nextDouble();
        System.out.println("Введіть координату y:");
        double y = scan.nextDouble();

        if (x > 0 && y > 0) {
            System.out.println("Точка знаходиться у I квадранті.");
        } else if (x < 0 && y > 0) {
            System.out.println("Точка знаходиться у II квадранті.");
        } else if (x < 0 && y < 0) {
            System.out.println("Точка знаходиться у III квадранті.");
        } else if (x > 0 && y < 0) {
            System.out.println("Точка знаходиться у IV квадранті.");
        } else {
            System.out.println("Точка лежить на осі координат або в початку координат.");
        }
    }
}