package Dificil;

public class VerificarSimetriaMatriz {

    public boolean verificarSimetria(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return true;

        if (!esCuadrada(matrix, 0)) return false;

        return verificarSimetria(matrix, 0, 1);
    }


    public boolean esCuadrada(int[][] matrix, int fila) {
        if (fila == matrix.length) return true;

        if (matrix[fila] == null || matrix[fila].length != matrix.length) {
            return false;
        }

        return esCuadrada(matrix, fila + 1);
    }


    public boolean verificarSimetria(int[][] matrix, int fila, int columna) {

        if (fila >= matrix.length) return true;

        if (columna >= matrix.length) {
            return verificarSimetria(matrix, fila + 1, fila + 2);
        }

        if (matrix[fila][columna] != matrix[columna][fila]) {
            return false;
        }

        return verificarSimetria(matrix, fila, columna + 1);
    }

    public static void main(String[] args) {
        VerificarSimetriaMatriz prueba = new VerificarSimetriaMatriz();

        int[][] simetrica = {
                {2, 4, 1},
                {4, 3, 5},
                {1, 5, 6}
        };

        int[][] noSimetrica = {
                {1, 2, 3},
                {0, 4, 5},
                {7, 8, 9}
        };

        System.out.println("Simétrica: " + prueba.verificarSimetria(simetrica));
        System.out.println("No simétrica: " + prueba.verificarSimetria(noSimetrica));
    }
}