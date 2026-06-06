package Examen;

import java.util.Arrays;

public class EliminarDuplicados {

    public static int[] eliminarDuplicados(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        if (arr.length == 0) return new int[]{};
        return eliminarDuplicados(arr, 0, new int[arr.length], 0);
    }

    public static int[] eliminarDuplicados(int[] arr, int indice, int[] resultado, int tamano) {

        if (indice == arr.length) return Arrays.copyOf(resultado, tamano);

        boolean duplicado = contiene(resultado, tamano, arr[indice]);

        if (!duplicado) {
            resultado[tamano] = arr[indice];
            tamano++;
        }

        return eliminarDuplicados(arr, indice + 1, resultado, tamano);
    }

    public static boolean contiene(int[] arr, int tamano, int valor) {
        if (tamano == 0) return false;
        if (arr[tamano - 1] == valor) return true;
        return contiene(arr, tamano - 1, valor);
    }

    public static void main(String[] args){

        System.out.println("=== [1, 2, 2, 3, 1] ===");
        int[] resultado = EliminarDuplicados.eliminarDuplicados(new int[]{1, 2, 2, 3, 1});
        System.out.println("Sin duplicados: " + Arrays.toString(resultado));


        System.out.println("\n=== [5, 5, 5, 5] ===");
        resultado = EliminarDuplicados.eliminarDuplicados(new int[]{5, 5, 5, 5});
        System.out.println("Sin duplicados: " + Arrays.toString(resultado));


        System.out.println("\n=== [1, 2, 3, 4] ===");
        resultado = EliminarDuplicados.eliminarDuplicados(new int[]{1, 2, 3, 4});
        System.out.println("Sin duplicados: " + Arrays.toString(resultado));


        System.out.println("\n=== Array vacío ===");
        resultado = EliminarDuplicados.eliminarDuplicados(new int[]{});
        System.out.println("Sin duplicados: " + Arrays.toString(resultado));

    }
}