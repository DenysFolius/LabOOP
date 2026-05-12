package lab1;

public class Task5 {
    public static void main(String[] args) {
        int number = 412;

        String reversedStr = new StringBuilder(String.valueOf(number)).reverse().toString();

        int result = Integer.parseInt(reversedStr);

        System.out.println("--- Завдання 5: Реверс ---");
        System.out.printf("Оригінал: %d => Реверс: %03d%n", number, result);
    }
}