package lab7;

import java.util.HashMap;
import java.util.Map;

public class Task2 {
    public static void main(String[] args) {
        // Створюємо телефонну книгу
        HashMap<String, String> phoneBook = new HashMap<>();

        // 1. Додаємо 10 записів (метод put)
        phoneBook.put("Шевченко", "+380501112233");
        phoneBook.put("Франко", "+380671112233");
        phoneBook.put("Леся Українка", "+380631112233");
        phoneBook.put("Коцюбинський", "+380991112233");
        phoneBook.put("Сковорода", "+380971112233");
        phoneBook.put("Довженко", "+380502223344");
        phoneBook.put("Стус", "+380672223344");
        phoneBook.put("Гончар", "+380632223344");
        phoneBook.put("Симоненко", "+380992223344");
        phoneBook.put("Костенко", "+380972223344");

        // Виведення інформації з книги за допомогою циклу
        System.out.println("--- Список абонентів ---");
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println("Прізвище: " + entry.getKey() + " | Телефон: " + entry.getValue());
        }

        // Пошук заданого номера за прізвищем (методи containsKey та get)
        System.out.println("\n--- Пошук абонента ---");
        String searchName = "Шевченко";
        if (phoneBook.containsKey(searchName)) {
            System.out.println("Номер абонента " + searchName + ": " + phoneBook.get(searchName));
        } else {
            System.out.println("У книзі відсутній такий абонент");
        }

        // Пошук відсутнього абонента для демонстрації повідомлення
        String missingName = "Невідомий";
        if (phoneBook.containsKey(missingName)) {
            System.out.println("Номер: " + phoneBook.get(missingName));
        } else {
            System.out.println("Для '" + missingName + "': У книзі відсутній такий абонент");
        }

        // Перевірка наявності значення (метод containsValue)
        System.out.println("\n--- Перевірка значення ---");
        String checkPhone = "+380671112233";
        if (phoneBook.containsValue(checkPhone)) {
            System.out.println("Номер " + checkPhone + " існує в базі.");
        }

        // Видалення довільного запису (метод remove) та виведення розміру (метод size)
        System.out.println("\n--- Видалення абонента ---");
        String nameToRemove = "Довженко";
        phoneBook.remove(nameToRemove);
        System.out.println("Абонента " + nameToRemove + " видалено.");
        
        System.out.println("Кількість записів у телефонній книзі після видалення: " + phoneBook.size());
    }
}