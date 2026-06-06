package Examen;

public class ContarNegativosMatriz {
    public int contarNegativos(int[][] matrix){
        if(matrix == null || matrix.length == 0) throw new IllegalArgumentException("Matriz está vacia");
        return contarNegativos(matrix,0,0);
    }

    public int contarNegativos(int[][] matrix, int fila, int columna) {
        if (matrix.length == fila) return 0;
        if (matrix[fila].length == columna) return contarNegativos(matrix, fila + 1, 0);
        if (matrix[fila][columna] < 0) return 1 + contarNegativos(matrix, fila, columna + 1);
        return contarNegativos(matrix, fila, columna+1);
    }

    public static void main(String[] args){

        ContarNegativosMatriz prueba = new ContarNegativosMatriz();
        int[][] matriz = {
                {-1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, -8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, -14, -15}  // Fila 4
        };
        System.out.println(prueba.contarNegativos(matriz));

    }
}
