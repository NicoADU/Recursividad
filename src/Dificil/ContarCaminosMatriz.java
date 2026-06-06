package Dificil;

public class ContarCaminosMatriz {

    public int contarCaminos(int[][] matrix) {
        if (matrix == null || matrix.length == 0)
            throw new IllegalArgumentException("No hay caminos disponibles para recorrer");
        return contarCaminos(matrix, 0, 0);
    }

    public int contarCaminos(int[][] matrix, int fila, int columna) {
        int totalFilas = matrix.length;
        int totalColumnas = matrix[0].length;

        // salirse de la matriz
        if (fila >= totalFilas || columna >= totalColumnas) return 0;

        // llegar a la celda destino
        if (fila == totalFilas - 1 && columna == totalColumnas - 1) return 1;

        // Moverse hacia abajo + moverse hacia la dereche
        int haciaAbajo = contarCaminos(matrix, fila + 1, columna);
        int haciaDerecha = contarCaminos(matrix, fila, columna + 1);

        return haciaAbajo + haciaDerecha;
    }

    public static void main(String[] args) {

        ContarCaminosMatriz contador = new ContarCaminosMatriz();


        int[][] matriz2x2 = {
                {1, 1},
                {1, 1}
        };
        System.out.println("Matriz 2x2: " + contador.contarCaminos(matriz2x2) + " caminos"); // 2


        int[][] matriz3x3 = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        System.out.println("Matriz 3x3: " + contador.contarCaminos(matriz3x3) + " caminos"); // 6


        int[][] matriz3x4 = {
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };
        System.out.println("Matriz 3x4: " + contador.contarCaminos(matriz3x4) + " caminos"); // 10


        int[][] matriz1x1 = {{1}};
        System.out.println("Matriz 1x1: " + contador.contarCaminos(matriz1x1) + " camino");  // 1

    }
}