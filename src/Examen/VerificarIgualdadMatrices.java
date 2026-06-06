package Examen;

public class VerificarIgualdadMatrices {

    public boolean verificarIgualdad(int[][]a,int[][]b){
        if(a == null || b == null) return false;
        if(a.length != b.length) return false;
        return verificarIgualdad(a,b,0,0);
    }

    public boolean verificarIgualdad(int[][]a,int[][]b,int fila,int columna){
        if(a.length == fila && b.length == fila) return true;
        if(a[fila] == null && b[fila] == null) return verificarIgualdad(a,b,fila+1,0);
        if(a[fila] == null || b[fila] == null) return false;
        if(a[fila].length != b[fila].length) return false;
        if(a[fila].length == columna || b[fila].length == columna) return verificarIgualdad(a,b,fila+1,0);
        if(a[fila][columna] == b[fila][columna]) return verificarIgualdad(a,b,fila,columna+1);
        return false;
    }

    public static void main(String[] args){
        VerificarIgualdadMatrices prueba = new VerificarIgualdadMatrices();
        int[][] matriz = {
                {-1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, -8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, -14, -15}  // Fila 4
        };
        int[][] matrix = {
                {-1, 2, 3},    // Fila 0
                {4, 5, 6},    // Fila 1
                {7, -8, 9},    // Fila 2
                {10, 11, 12}, // Fila 3
                {13, -14, -14}  // Fila 4
        };

        System.out.println(prueba.verificarIgualdad(matrix,matriz));
    }
}
