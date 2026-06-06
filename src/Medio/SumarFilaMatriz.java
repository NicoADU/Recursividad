package Medio;

public class SumarFilaMatriz {
    public int sumarFila(int[][] matrix,int fila){
        if(matrix == null) throw new IllegalArgumentException("Matriz está vacia");
        if (fila < 0 || fila >= matrix.length) throw new IllegalArgumentException("Fila fuera de rango");
        if (matrix[fila] == null) throw new IllegalArgumentException("La fila es null");
        return sumarFila(matrix,fila,0);
    }

    public int sumarFila(int[][] matrix,int fila, int index){
        if(index == matrix[fila].length) return 0;
        return matrix[fila][index] + sumarFila(matrix, fila, index+1);
    }

    public static void main(String[] args){
        SumarFilaMatriz prueba = new SumarFilaMatriz();
        int[][] matriz = {
                {1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, 8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, 14, 15}  // Fila 4
        };

        System.out.println(prueba.sumarFila(matriz,2));
    }
}
