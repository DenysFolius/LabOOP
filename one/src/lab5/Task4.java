package lab5;

public class Task4 {
    public static int getMaxFromArray(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Помилка: Масив порожній або не ініціалізований.");
        }
        
        int max = array[0];
        for (int num : array) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}
