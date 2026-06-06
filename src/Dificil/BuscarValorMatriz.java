package Dificil;

public class BuscarValorMatriz {

    public boolean buscarValor(int[][] matrix,int valor){
        if(matrix == null || matrix.length == 0) throw new IllegalArgumentException("Matriz está vacía");
        return buscarValor(matrix,valor,0,0);
    }

    public boolean buscarValor(int[][] matrix,int valor ,int fila, int columna){
        if(matrix.length == fila) return false;
        if(matrix[fila] == null) return buscarValor(matrix, valor,fila+1, 0);
        if(matrix[fila].length == columna) return buscarValor(matrix,valor, fila+1, 0);
        if(matrix[fila][columna] == valor) return true;
        return buscarValor(matrix, valor, fila, columna+1);
    }

    public static void main(String[] args){
        BuscarValorMatriz  prueba = new BuscarValorMatriz();
        int[][] matriz = {
                {1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, 8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, 14, 15}  // Fila 4
        };

        System.out.println(prueba.buscarValor(matriz,16));
        System.out.println(prueba.buscarValor(matriz,11));
    }
}
