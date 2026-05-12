package lab3;

public class Task4 {
    public static void main(String[] args) {
        for (int h = 0; h < 3; h++) {
            for (int m = 0; m < 60; m++) {
                for (int s = 0; s < 60; s++) {
                    System.out.println(h + " h " + m + " min " + s + " sec");
                }
            }
        }
    }
}
