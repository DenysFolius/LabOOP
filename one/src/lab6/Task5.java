package lab6;

import java.util.Scanner;

public class Task5 {
    protected int[][] matrix = new int[3][3];

    public void inputMatrix() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть 9 елементів матриці 3x3 (через пробіл або Enter):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(scanner.hasNextInt()) {
                    matrix[i][j] = scanner.nextInt();
                }
            }
        }
        scanner.close(); 
    }

    public void setMatrix(int[][] values) {
        this.matrix = values;
    }

    public void printMatrix() {
        System.out.println("Матриця у квадратній формі:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public void printTransposed() {
        System.out.println("Транспонована матриця:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[j][i] + "\t"); 
            }
            System.out.println();
        }
    }
}