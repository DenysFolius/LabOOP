package lab6;

public class Task6 extends Task5 {
    private String matrixName;
    private boolean isDiagonal; 
    private String creationDate; 

    public Task6(String matrixName, String creationDate) {
        this.matrixName = matrixName;
        this.creationDate = creationDate;
    }

    private void checkDiagonal() {
        isDiagonal = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i != j && matrix[i][j] != 0) {
                    isDiagonal = false;
                    break;
                }
            }
        }
    }

    @Override
    public void printMatrix() {
        checkDiagonal();
        System.out.println("\n--- Детальна інформація про матрицю ---");
        System.out.println("Назва: " + matrixName);
        System.out.println("Дата створення: " + creationDate);
        super.printMatrix();
        System.out.println("Ця матриця " + (isDiagonal ? "є діагональною." : "НЕ є діагональною."));
        System.out.println("---------------------------------------");
    }
}