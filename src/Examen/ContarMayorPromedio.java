package Examen;

public class ContarMayorPromedio {

    public int contarMayorPromedio(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        if (arr.length == 0) throw new IllegalArgumentException("El array no puede estar vacío");

        double promedio = sumar(arr, 0) / (double) arr.length;
        System.out.println("Promedio: " + promedio);

        return contar(arr, promedio, 0);
    }

    private int sumar(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + sumar(arr, index + 1);
    }

    private int contar(int[] arr, double promedio, int index) {
        if (index == arr.length) return 0;

        int encontrado = arr[index] > promedio ? 1 : 0;

        return encontrado + contar(arr, promedio, index + 1);
    }

    public static void main(String[] args){
        ContarMayorPromedio cmp = new ContarMayorPromedio();

        System.out.println("=== [1, 2, 3, 4, 5] ===");
        System.out.println("Mayores al promedio: " + cmp.contarMayorPromedio(new int[]{1, 2, 3, 4, 5}));

        System.out.println("\n=== [1, 2, 3, 8, 9] ===");
        System.out.println("Mayores al promedio: " + cmp.contarMayorPromedio(new int[]{1, 2, 3, 8, 9}));

        System.out.println("\n=== [5, 5, 5, 5] ===");
        System.out.println("Mayores al promedio: " + cmp.contarMayorPromedio(new int[]{5, 5, 5, 5}));

        System.out.println("\n=== [7] ===");
        System.out.println("Mayores al promedio: " + cmp.contarMayorPromedio(new int[]{7}));

        System.out.println("\n=== [-5, -3, 1, 2] ===");
        System.out.println("Mayores al promedio: " + cmp.contarMayorPromedio(new int[]{-5, -3, 1, 2}));

    }
}