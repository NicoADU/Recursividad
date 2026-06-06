package Examen;

public class ContarMayoresAValor {

    public int contarMayores(int[] arr, int valor) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        return contarMayores(arr, valor, 0);
    }

    public int contarMayores(int[] arr, int valor, int index) {
        if (index == arr.length) return 0;

        int encontrado = arr[index] > valor ? 1 : 0;

        return encontrado + contarMayores(arr, valor, index + 1);
    }

    public static void main(String[] args){
        ContarMayoresAValor cmv = new ContarMayoresAValor();

        System.out.println("=== [1, 5, 3, 8, 2] mayores que 3 ===");
        System.out.println("Cantidad: " + cmv.contarMayores(new int[]{1, 5, 3, 8, 2}, 3));

        System.out.println("\n=== [1, 2, 3, 4, 5] mayores que 0 ===");
        System.out.println("Cantidad: " + cmv.contarMayores(new int[]{1, 2, 3, 4, 5}, 0));

        System.out.println("\n=== [1, 2, 3] mayores que 10 ===");
        System.out.println("Cantidad: " + cmv.contarMayores(new int[]{1, 2, 3}, 10));

        System.out.println("\n=== [5, 5, 5] mayores que 5 ===");
        System.out.println("Cantidad: " + cmv.contarMayores(new int[]{5, 5, 5}, 5));

        System.out.println("\n=== [-3, -1, 0, 2] mayores que -1 ===");
        System.out.println("Cantidad: " + cmv.contarMayores(new int[]{-3, -1, 0, 2}, -1));

    }
}