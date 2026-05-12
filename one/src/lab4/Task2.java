package lab4;

public class Task2 {
    public static void run() {
        int[] numbers = {2, 17, 13, 6, 22, 31, 45, 66, 100, -18};

        System.out.print("Цикл while: ");
        int i = 0;
        while (i < numbers.length) {
            System.out.print(numbers[i++] + " ");
        }

        System.out.print("\nЦикл for: ");
        for (int j = 0; j < numbers.length; j++) {
            System.out.print(numbers[j] + " ");
        }

        System.out.print("\nНепарні індекси (while): ");
        int k = 1;
        while (k < numbers.length) {
            System.out.print(numbers[k] + " ");
            k += 2;
        }

        System.out.print("\nПарні індекси (for): ");
        for (int m = 0; m < numbers.length; m += 2) {
            System.out.print(numbers[m] + " ");
        }

        System.out.print("\nЗворотній порядок: ");
        for (int n = numbers.length - 1; n >= 0; n--) {
            System.out.print(numbers[n] + " ");
        }
        System.out.println();
    }
}