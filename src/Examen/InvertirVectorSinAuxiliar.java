package Examen;

import java.util.Arrays;

public class InvertirVectorSinAuxiliar {

    public int[] invertir(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        if (arr.length == 0) return arr;
        invertir(arr, 0, arr.length - 1);
        return arr;
    }

    public void invertir(int[] arr, int izquierda, int derecha) {
        if (izquierda >= derecha) return;
        int temp        = arr[izquierda];
        arr[izquierda]  = arr[derecha];
        arr[derecha]    = temp;
        invertir(arr, izquierda + 1, derecha - 1);
    }

    public static void main(String[] args){
        InvertirVectorSinAuxiliar iv = new InvertirVectorSinAuxiliar();

        System.out.println("=== [1, 2, 3, 4, 5] ===");
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println("Original:  " + Arrays.toString(arr1));
        iv.invertir(arr1);
        System.out.println("Invertido: " + Arrays.toString(arr1)); // [5, 4, 3, 2, 1]

        System.out.println("\n=== [10, 20, 30, 40] ===");
        int[] arr2 = {10, 20, 30, 40};
        System.out.println("Original:  " + Arrays.toString(arr2));
        iv.invertir(arr2);
        System.out.println("Invertido: " + Arrays.toString(arr2)); // [40, 30, 20, 10]

        System.out.println("\n=== [7] ===");
        int[] arr3 = {7};
        System.out.println("Original:  " + Arrays.toString(arr3));
        iv.invertir(arr3);
        System.out.println("Invertido: " + Arrays.toString(arr3)); // [7]

        System.out.println("\n=== Array vacío ===");
        int[] arr4 = {};
        System.out.println("Original:  " + Arrays.toString(arr4));
        iv.invertir(arr4);
        System.out.println("Invertido: " + Arrays.toString(arr4)); // []

    }
}