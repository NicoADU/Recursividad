package Examen;

public class SumarImparesEntre {

    public int sumarImparesEntre(int n, int m) {
        if (n > m) throw new IllegalArgumentException("n no puede ser mayor que m");
        return sumarImparesEntre(n, m, n);
    }

    public int sumarImparesEntre(int n, int m, int actual) {

        if (actual > m) return 0;


        int valor = (actual % 2 != 0) ? actual : 0;

        return valor + sumarImparesEntre(n, m, actual + 1);
    }

    public static void main(String[] args){
        SumarImparesEntre si = new SumarImparesEntre();

        System.out.println("=== Impares entre 1 y 10 ===");
        System.out.println("Suma: " + si.sumarImparesEntre(1, 10));

        System.out.println("\n=== Impares entre 1 y 6 ===");
        System.out.println("Suma: " + si.sumarImparesEntre(1, 6));

        System.out.println("\n=== Impares entre 3 y 7 ===");
        System.out.println("Suma: " + si.sumarImparesEntre(3, 7));

        System.out.println("\n=== Impares entre 5 y 5 ===");
        System.out.println("Suma: " + si.sumarImparesEntre(5, 5));

        System.out.println("\n=== Impares entre 4 y 4 ===");
        System.out.println("Suma: " + si.sumarImparesEntre(4, 4));

    }
}