package lab2;

import java.util.Scanner;

public class Task3 {
    public static void run(Scanner scan) {
        System.out.println("Введіть ціле число:");
        int number = scan.nextInt();

        boolean isTwoDigit = (Math.abs(number) >= 10 && Math.abs(number) <= 99);
        boolean isEven = (number % 2 == 0);

        if (isTwoDigit && isEven) {
            System.out.println("Число є двозначним і парним.");
        } else {
            System.out.println("Число НЕ відповідає умовам (не є двозначним або не є парним).");
        }
    }
}