package lab3;

public class Task1 {
    public static void main(String[] args) {
        String phrase = "Обєктно орієнтоване";
        
        System.out.println("--- Цикл for ---");
        for (int i = 1; i <= 50; i++) {
            System.out.println(i + ". " + phrase);
        }

        System.out.println("\n--- Цикл while ---");
        int j = 1;
        while (j <= 50) {
            System.out.println(j + ". " + phrase);
            j++;
        }
    }
}