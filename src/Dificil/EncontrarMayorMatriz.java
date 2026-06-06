package Dificil;



public class EncontrarMayorMatriz {

    public Integer encontrarMayor(Integer[][] matrix){
        if(matrix == null || matrix.length == 0) throw new IllegalArgumentException("Matriz está vacía");
        Integer mayor = primerNoNulo(matrix);
        return encontrarMayor(matrix,mayor,0,0);
    }

    public Integer primerNoNulo(Integer[][] matrix){
        if(matrix == null || matrix.length == 0) throw new IllegalArgumentException("Matriz está vacía");
        return primerNoNulo(matrix,0,0);
    }

    public Integer primerNoNulo(Integer[][] matrix, int fila, int columna){
        if(matrix.length == fila) throw new IllegalArgumentException("Matriz no tiene elementos no nulos");
        if(matrix[fila] == null ) return primerNoNulo(matrix,fila+1,0);
        if(matrix[fila].length == columna) return primerNoNulo(matrix,fila+1,0);
        if(matrix[fila][columna] != null) return matrix[fila][columna];
        return primerNoNulo(matrix,fila,columna+1);
    }

    public Integer encontrarMayor(Integer[][] matrix, Integer mayor, int fila, int columna){
        if(matrix.length == fila) return mayor;
        if(matrix[fila] == null) return encontrarMayor(matrix,mayor,fila+1,0);
        if(matrix[fila].length == columna) return encontrarMayor(matrix,mayor,fila+1,0);
        if(matrix[fila][columna] == null) return encontrarMayor(matrix,mayor,fila,columna+1);
        if(matrix[fila][columna] >= mayor) mayor = matrix[fila][columna];
        return encontrarMayor(matrix,mayor,fila,columna+1);
    }

    public static void main(String[] args){
        EncontrarMayorMatriz  prueba = new EncontrarMayorMatriz();
        Integer[][] matriz = {
                {-13445, -432, -453},    // Fila 0
                {-443, -5, -536},    // Fila 1
                {-7, -338, -469},    // Fila 2
                {-4610, -646411, -4612}, // Fila 3
                {-413, -314, -615}  // Fila 4
        };

        System.out.println(prueba.encontrarMayor(matriz));
    }

}
