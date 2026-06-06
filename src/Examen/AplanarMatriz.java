package Examen;

import java.util.Arrays;

public class AplanarMatriz {

    public int[] aplanar(int[][] matrix) {
        if (matrix == null) throw new IllegalArgumentException("La matriz no puede ser nula");
        if (matrix.length == 0) throw new IllegalArgumentException("La matriz no puede estar vacía");

        int total = contarElementos(matrix, 0);
        int[] resultado = new int[total];
        aplanar(matrix, resultado, 0, 0, 0);
        return resultado;
    }


    private int contarElementos(int[][] matrix, int fila) {
        if (fila == matrix.length) return 0;
        return matrix[fila].length + contarElementos(matrix, fila + 1);
    }

    public void aplanar(int[][] matrix, int[] resultado, int fila, int columna, int pos) {
        if (fila == matrix.length) return;

        if (columna == matrix[fila].length) {
            aplanar(matrix, resultado, fila + 1, 0, pos);
            return;
        }

        resultado[pos] = matrix[fila][columna];

        aplanar(matrix, resultado, fila, columna + 1, pos + 1);
    }

    public static void main(String[] args){
        AplanarMatriz am = new AplanarMatriz();

        System.out.println("=== Matriz 2x3 ===");
        int[][] matriz2x3 = {
                {1, 2, 3},
                {4, 5, 6}
        };
        System.out.println("Original:  " + Arrays.deepToString(matriz2x3));
        System.out.println("Aplanada:  " + Arrays.toString(am.aplanar(matriz2x3)));

        System.out.println("\n=== Matriz 3x3 ===");
        int[][] matriz3x3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Original:  " + Arrays.deepToString(matriz3x3));
        System.out.println("Aplanada:  " + Arrays.toString(am.aplanar(matriz3x3)));

        System.out.println("\n=== Matriz irregular ===");
        int[][] matrizIrregular = {
                {1, 2},
                {3, 4, 5},
                {6}
        };
        System.out.println("Original:  " + Arrays.deepToString(matrizIrregular));
        System.out.println("Aplanada:  " + Arrays.toString(am.aplanar(matrizIrregular)));

        System.out.println("\n=== Matriz 1x1 ===");
        int[][] matriz1x1 = {{42}};
        System.out.println("Original:  " + Arrays.deepToString(matriz1x1));
        System.out.println("Aplanada:  " + Arrays.toString(am.aplanar(matriz1x1)));

    }
}