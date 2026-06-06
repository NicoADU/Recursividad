package Examen;

public class BuscarPosicionElemento {
    public int buscarPosicion(int[] arr, int valor) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        return buscarPosicion(arr, valor, 0);
    }

    public int buscarPosicion(int[] arr, int valor, int index) {
        if (index == arr.length) return -1;

        if (arr[index] == valor) return index;

        return buscarPosicion(arr, valor, index + 1);
    }

    public static void main(String[] args){
        BuscarPosicionElemento bpe = new BuscarPosicionElemento();

        System.out.println("=== [5, 3, 8, 1, 3] buscando 8 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{5, 3, 8, 1, 3}, 8));

        System.out.println("\n=== [5, 3, 8, 1, 3] buscando 3 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{5, 3, 8, 1, 3}, 3));

        System.out.println("\n=== [9, 2, 4, 6] buscando 9 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{9, 2, 4, 6}, 9));

        System.out.println("\n=== [1, 2, 3, 4, 5] buscando 5 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{1, 2, 3, 4, 6}, 6));

        System.out.println("\n=== [1, 2, 3] buscando 99 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{1, 2, 3}, 99));

        System.out.println("\n=== [7] buscando 7 ===");
        System.out.println("Posición: " + bpe.buscarPosicion(new int[]{7}, 7));

    }
}
