package lab2;

import java.util.Scanner;

public class Task4_2 {
    public static void run(Scanner scan) {
        System.out.println("Введіть номер дня тижня (1-7):");
        int day = scan.nextInt();

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Це робочий день.");
                break;
            case 6:
            case 7:
                System.out.println("Це вихідний день.");
                break;
            default:
                System.out.println("Невірний номер дня. Будь ласка, введіть число від 1 до 7.");
        }
    }
}