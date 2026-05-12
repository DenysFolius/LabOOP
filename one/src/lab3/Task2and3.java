package lab3;

public class Task2and3 {
    public static void main(String[] args) {
        // Завдання 2: Цикл for
        System.out.println("--- Час (Цикл for) ---");
        for (int h = 0; h < 3; h++) {
            for (int m = 0; m < 60; m++) {
                System.out.println(h + " h " + m + " min");
            }
        }

        // Завдання 3: Цикл while
        System.out.println("\n--- Час (Цикл while) ---");
        int h = 0;
        while (h < 3) {
            int m = 0;
            while (m < 60) {
                System.out.println(h + " h " + m + " min");
                m++;
            }
            h++;
        }
    }
}
