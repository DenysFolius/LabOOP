package lab8;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Task1 {
    public static void execute(String fileName, int min, int max, int numbersCount) {
        File file = new File(fileName);
        
        try {
            // Перевірка існування файлу та його створення за потреби 
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("Файл " + fileName + " не знайдено. Створено новий файл.");
            } else {
                System.out.println("Файл " + fileName + " знайдено.");
            }

            // Використання FileWriter для символьного запису 
            try (FileWriter writer = new FileWriter(file)) {
                Random random = new Random();
                System.out.print("Згенеровані числа для запису: ");
                
                for (int i = 0; i < numbersCount; i++) {
                    // Формула генерування випадкового числа в межах [b1, b2] [cite: 42]
                    int randNum = random.nextInt(max - min + 1) + min;
                    System.out.print(randNum + " ");
                    writer.write(randNum + " ");
                }
                System.out.println("\nУспішно записано " + numbersCount + " чисел у файл.");
            }
        } catch (IOException e) {
            System.out.println("Сталася помилка при роботі з файлом: " + e.getMessage());
        }
    }
}