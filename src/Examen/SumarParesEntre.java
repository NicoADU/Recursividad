package Examen;

public class SumarParesEntre {

    public int sumarPares(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        return sumarPares(n, 0);
    }

    public int sumarPares(int n, int actual) {
        if (actual > n) return 0;

        int valor = (actual % 2 == 0) ? actual : 0;

        return valor + sumarPares(n, actual + 1);
    }

    public static void main(String[] args){
        SumarParesEntre sp = new SumarParesEntre();

        System.out.println("=== Pares hasta 10 ===");
        System.out.println("Suma: " + sp.sumarPares(10));

        System.out.println("\n=== Pares hasta 6 ===");
        System.out.println("Suma: " + sp.sumarPares(6));

        System.out.println("\n=== Pares hasta 7 ===");
        System.out.println("Suma: " + sp.sumarPares(7));

        System.out.println("\n=== Pares hasta 0 ===");
        System.out.println("Suma: " + sp.sumarPares(0));

        System.out.println("\n=== Pares hasta 1 ===");
        System.out.println("Suma: " + sp.sumarPares(1));
    }
}