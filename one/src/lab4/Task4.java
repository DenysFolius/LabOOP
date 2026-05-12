package lab4;

import java.util.Arrays;

public class Task4 {
    public static void run() {
        int[] numbers = {2, 17, 13, 6, 22, 31, 45, 66, 100, -18};
        System.out.println("Оригінальний масив: " + numbers);

        for (int i = 0; i < numbers.length; i++) {
            // Перевірка на непарність (враховуючи від'ємні числа)
            if (numbers[i] % 2 != 0) {
                numbers[i] = -numbers[i];
            }
        }

        System.out.println("Після зміни знаку непарних: " + Arrays.toString(numbers));
    }
}