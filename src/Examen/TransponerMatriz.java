package Examen;

import java.util.Arrays;

public class TransponerMatriz {

    public int[][] transponerMatriz(int[][] matrix) {
        if (matrix == null) return null;
        if (matrix.length == 0) throw new IllegalArgumentException("No se puede transponer matriz vacía");

        int[][] resultado = new int[matrix[0].length][matrix.length];
        return transponerMatriz(matrix, resultado, 0, 0);
    }

    public int[][] transponerMatriz(int[][] matrix, int[][] resultado, int fila, int columna) {
        if (fila == matrix.length) return resultado;

        if (columna == matrix[fila].length)
            return transponerMatriz(matrix, resultado, fila + 1, 0); // ← bug corregido

        resultado[columna][fila] = matrix[fila][columna];

        return transponerMatriz(matrix, resultado, fila, columna + 1);
    }

    public static void main(String[] args){

        TransponerMatriz tm = new TransponerMatriz();


        System.out.println("=== Matriz 2x3 ===");
        int[][] matriz2x3 = {
                {1, 2, 3},
                {4, 5, 6}
        };
        int[][] resultado = tm.transponerMatriz(matriz2x3);
        System.out.println("Original:    " + Arrays.deepToString(matriz2x3)); // [[1,2,3],[4,5,6]]
        System.out.println("Transpuesta: " + Arrays.deepToString(resultado));  // [[1,4],[2,5],[3,6]]


        System.out.println("\n=== Matriz 3x3 ===");
        int[][] matriz3x3 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        resultado = tm.transponerMatriz(matriz3x3);
        System.out.println("Original:    " + Arrays.deepToString(matriz3x3));
        System.out.println("Transpuesta: " + Arrays.deepToString(resultado)); // [[1,4,7],[2,5,8],[3,6,9]]


        System.out.println("\n=== Matriz 1x4 ===");
        int[][] matriz1x4 = {{1, 2, 3, 4}};
        resultado = tm.transponerMatriz(matriz1x4);
        System.out.println("Original:    " + Arrays.deepToString(matriz1x4));
        System.out.println("Transpuesta: " + Arrays.deepToString(resultado)); // [[1],[2],[3],[4]]


        System.out.println("\n=== Matriz nula ===");
        resultado = tm.transponerMatriz(null);
        System.out.println("Resultado: " + resultado); // null
    }
}