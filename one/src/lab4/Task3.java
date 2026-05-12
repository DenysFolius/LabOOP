package lab4;

import java.util.Scanner;

public class Task3 {
    public static void main(Scanner scan) {
        System.out.print("Введіть кількість елементів n: ");
        int n = scan.nextInt();
        double[] array = new double[n];
        double sum = 0;

        System.out.println("Введіть " + n + " дійсних чисел:");
        for (int i = 0; i < n; i++) {
            array[i] = scan.nextDouble();
            sum += array[i];
        }

        System.out.println("Сума елементів масиву: " + sum);
    }
}