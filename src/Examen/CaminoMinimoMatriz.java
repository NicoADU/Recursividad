package Examen;

public class CaminoMinimoMatriz {

    public int caminoMinimo(int[][] matrix) {
        if (matrix == null || matrix.length == 0)
            throw new IllegalArgumentException("Matriz nula o vacía");
        return caminoMinimo(matrix, 0, 0);
    }

    public int caminoMinimo(int[][] matrix, int fila, int columna) {
        int totalFilas    = matrix.length;
        int totalColumnas = matrix[0].length;


        if (fila >= totalFilas || columna >= totalColumnas) return Integer.MAX_VALUE;


        if (fila == totalFilas - 1 && columna == totalColumnas - 1)
            return matrix[fila][columna];


        int haciaAbajo   = caminoMinimo(matrix, fila + 1, columna);
        int haciaDerecha = caminoMinimo(matrix, fila, columna + 1);


        return matrix[fila][columna] + Math.min(haciaAbajo, haciaDerecha);
    }

    public static void main(String[] args){

        CaminoMinimoMatriz cmm = new CaminoMinimoMatriz();


        System.out.println("=== Matriz 3x3 ===");
        int[][] matriz3x3 = {
                {1, 3, 1},
                {1, 5, 1},
                {4, 2, 1}
        };
        System.out.println("Camino mínimo: " + cmm.caminoMinimo(matriz3x3)); // 7


        System.out.println("\n=== Matriz 2x2 ===");
        int[][] matriz2x2 = {
                {1, 4},
                {2, 3}
        };
        System.out.println("Camino mínimo: " + cmm.caminoMinimo(matriz2x2)); // 6


        System.out.println("\n=== Matriz 1x1 ===");
        int[][] matriz1x1 = {{5}};
        System.out.println("Camino mínimo: " + cmm.caminoMinimo(matriz1x1)); // 5


        System.out.println("\n=== Matriz 1x4 ===");
        int[][] matriz1x4 = {{1, 2, 3, 4}};
        System.out.println("Camino mínimo: " + cmm.caminoMinimo(matriz1x4)); // 10
    }
}