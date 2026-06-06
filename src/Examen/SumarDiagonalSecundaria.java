package Examen;

public class SumarDiagonalSecundaria {

    public int sumarDiagonalSecundaria(int[][] matrix) {
        if (matrix == null) throw new IllegalArgumentException("La matriz no puede ser nula");
        if (matrix.length == 0) throw new IllegalArgumentException("La matriz no puede estar vacía");
        return sumarDiagonalSecundaria(matrix, 0);
    }

    public int sumarDiagonalSecundaria(int[][] matrix, int fila) {
        if (fila == matrix.length) return 0;

        int columna = matrix.length - 1 - fila;

        return matrix[fila][columna] + sumarDiagonalSecundaria(matrix, fila + 1);
    }

    public static void main(String[] args){
        SumarDiagonalSecundaria sds = new SumarDiagonalSecundaria();


        System.out.println("=== Matriz 3x3 ===");
        int[][] matriz3x3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Diagonal secundaria: " + sds.sumarDiagonalSecundaria(matriz3x3)); // 15
        System.out.println("\n=== Matriz 4x4 ===");
        int[][] matriz4x4 = {
                { 1,  2,  3,  4},
                { 5,  6,  7,  8},
                { 9, 10, 11, 12},
                {13, 14, 15, 16}
        };
        System.out.println("Diagonal secundaria: " + sds.sumarDiagonalSecundaria(matriz4x4)); // 4+7+10+13 = 34


        System.out.println("\n=== Matriz 1x1 ===");
        int[][] matriz1x1 = {{5}};
        System.out.println("Diagonal secundaria: " + sds.sumarDiagonalSecundaria(matriz1x1)); // 5


        System.out.println("\n=== Matriz con negativos ===");
        int[][] matrizNeg = {
                {-1,  2, -3},
                { 4, -5,  6},
                {-7,  8, -9}
        };
        System.out.println("Diagonal secundaria: " + sds.sumarDiagonalSecundaria(matrizNeg)); // -3+(-5)+(-7) = -15

    }
}