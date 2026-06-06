package Examen;
public class ContarCaracteres {

    //Regla: No usar .length()

    public int contarCaracteres(String s) {
        if (s == null) throw new IllegalArgumentException("La cadena no puede ser nula");
        return contarCaracteres(s, 0);
    }

    public int contarCaracteres(String s, int index) {
       //Ya que IsEmpty() incumple la restricción de no usar .length(), mejor atrapar excepción y cortar recursión
        try {
            s.charAt(index);
        } catch (StringIndexOutOfBoundsException e) {
            return 0;
        }

        return 1 + contarCaracteres(s, index + 1);
    }

    public static void main(String[] args){
        ContarCaracteres cc = new ContarCaracteres();

        System.out.println("=== 'Hola' ===");
        System.out.println("Caracteres: " + cc.contarCaracteres("Hola"));

        System.out.println("\n=== 'Hola Mundo' ===");
        System.out.println("Caracteres: " + cc.contarCaracteres("Hola Mundo"));

        System.out.println("\n=== Cadena vacía ===");
        System.out.println("Caracteres: " + cc.contarCaracteres(""));

        System.out.println("\n=== 'A' ===");
        System.out.println("Caracteres: " + cc.contarCaracteres("A"));

        System.out.println("\n=== 'Java!@#' ===");
        System.out.println("Caracteres: " + cc.contarCaracteres("Java!@#"));
    }
}