package lab5;

public class Task2 {

    // Метод приймає три числа, виводить та повертає найменше
    public static double getAndPrintMinOfThree(double a, double b, double c) {
        double min = Math.min(a, Math.min(b, c));
        System.out.println("Найменше число серед (" + a + ", " + b + ", " + c + ") дорівнює: " + min);
        return min;
    }
}
