package Examen;

public class VerificarVectorOrdenado {

    public boolean verificarOrdenado(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("El array no puede ser nulo");
        if (arr.length <= 1) return true;
        return verificarOrdenado(arr, 0);
    }

    public boolean verificarOrdenado(int[] arr, int index) {
        if (index == arr.length - 1) return true;

        if (arr[index] > arr[index + 1]) return false;

        return verificarOrdenado(arr, index + 1);
    }

    public static void main(String[] args){
        VerificarVectorOrdenado vvo = new VerificarVectorOrdenado();

        System.out.println("=== [1, 2, 3, 4, 5] ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{1, 2, 3, 4, 5}));

        System.out.println("\n=== [1, 3, 5, 4, 7] ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{1, 3, 5, 4, 7}));

        System.out.println("\n=== [2, 2, 2, 2] ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{2, 2, 2, 2}));

        System.out.println("\n=== [5, 4, 3, 2, 1] ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{5, 4, 3, 2, 1}));

        System.out.println("\n=== [7] ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{7}));

        System.out.println("\n=== Array vacío ===");
        System.out.println("Ordenado: " + vvo.verificarOrdenado(new int[]{}));

    }

}