package lab4;

import java.util.Arrays;

public class Task1 {
    public static void run() {
        int[] evenNumbers = new int[50];
        int[] oddNumbers = new int[50];

        // Заповнення парними числами (2, 4, 6...)
        for (int i = 0; i < evenNumbers.length; i++) {
            evenNumbers[i] = (i + 1) * 2;
        }

        // Заповнення непарними числами (1, 3, 5...)
        for (int i = 0; i < oddNumbers.length; i++) {
            oddNumbers[i] = i * 2 + 1;
        }

        System.out.println("Парні числа: " + Arrays.toString(evenNumbers));
        System.out.println("Непарні числа: " + Arrays.toString(oddNumbers));
    }
}