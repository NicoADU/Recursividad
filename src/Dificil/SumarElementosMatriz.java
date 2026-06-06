package Dificil;


public class SumarElementosMatriz {
    public int sumarElementosMatriz(int[][] matrix){
        if(matrix == null || matrix.length == 0) throw new IllegalArgumentException("Matriz está vacía");
        return sumarElementosMatriz(matrix,0,0);
    }

    public int sumarElementosMatriz(int[][] matrix, int fila, int columna){
        if(matrix.length == fila) return 0;
        if(matrix[fila] == null) return sumarElementosMatriz(matrix, fila + 1, 0);
        if(matrix[fila].length == columna) return sumarElementosMatriz(matrix,fila+1,0);
        return matrix[fila][columna] + sumarElementosMatriz(matrix,fila,columna+1);
    }

    public static void main(String[] args){
        SumarElementosMatriz prueba = new SumarElementosMatriz();
        int[][] matriz = {
                {1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, 8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, 14, 15}  // Fila 4
        };

        System.out.println(prueba.sumarElementosMatriz(matriz));
    }
}
