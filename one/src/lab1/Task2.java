package lab1;

import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        List<String> words = List.of(
            "Сучасна", "мова", "Java", "надає", "потужні", "інструменти", 
            "для", "написання", "чистого", "та", "зрозумілого", "коду"
        );

        // Використовуємо вбудований метод String.join для елегантності
        String sentence = String.join(" ", words) + ".";

        System.out.println("--- Завдання 2: Речення ---");
        System.out.println(sentence);
    }
}
