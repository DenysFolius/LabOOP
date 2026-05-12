package lab5;

public class Task3 {

    // Метод для виведення масиву в консоль
    public static void printArray(int[] array) {
        System.out.print("Елементи масиву: [ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

}