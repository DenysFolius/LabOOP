package lab8;

import java.io.FileReader;
import java.io.IOException;

public class Task2 {
    public static void execute(String fileName) {
        System.out.println("Читання з файлу " + fileName + ":");
        
        // Використання FileReader для символьного читання 
        try (FileReader reader = new FileReader(fileName)) {
            int character;
            // Посимвольне зчитування та виведення на консоль 
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println(); // Перехід на новий рядок після виведення всього вмісту
        } catch (IOException e) {
            System.out.println("Сталася помилка при читанні файлу: " + e.getMessage());
        }
    }
}