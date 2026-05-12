package lab1;

import java.util.Arrays;

public class Task1 {
    public static void main(String[] args) {
        int[] numbers = {100, 2, 5, 2, 1, 3, 2, 4, 1, 1};

        int sum = Arrays.stream(numbers).sum();

        int difference = Arrays.stream(numbers)
                               .reduce((a, b) -> a - b)
                               .orElse(0);

        long product = Arrays.stream(numbers)
                             .mapToLong(n -> n)
                             .reduce(1, (a, b) -> a * b);

        double quotient = Arrays.stream(numbers)
                                .mapToDouble(n -> n)
                                .reduce((a, b) -> a / b)
                                .orElse(0);

        System.out.println("--- Завдання 1: Результати ---");
        System.out.println("Сума: " + sum);
        System.out.println("Різниця: " + difference);
        System.out.println("Добуток: " + product);
        System.out.printf("Ділення: %.5f%n", quotient);
    }
}
