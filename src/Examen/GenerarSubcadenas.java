package Examen;

public class GenerarSubcadenas {

    public void generarSubcadenas(String s) {
        if (s == null) throw new IllegalArgumentException("La cadena no puede ser nula");
        if (s.isEmpty()) {
            System.out.println("(cadena vacía)");
            return;
        }
        generarSubcadenas(s, 0, 1);
    }

    public void generarSubcadenas(String s, int inicio, int fin) {
        if (inicio == s.length()) return;

        if (fin > s.length()) {
            generarSubcadenas(s, inicio + 1, inicio + 2);
            return;
        }

        System.out.println(s.substring(inicio, fin));
        generarSubcadenas(s, inicio, fin + 1);
    }

    public static void main(String[] args){
        GenerarSubcadenas gs = new GenerarSubcadenas();

        System.out.println("=== Subcadenas de 'ABC' ===");
        gs.generarSubcadenas("ABC");

        System.out.println("\n=== Subcadenas de 'AB' ===");
        gs.generarSubcadenas("AB");

        System.out.println("\n=== Subcadenas de 'A' ===");
        gs.generarSubcadenas("A");

        System.out.println("\n=== Cadena vacía ===");
        gs.generarSubcadenas("");
    }

}