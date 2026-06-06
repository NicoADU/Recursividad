package Examen;

public class ContarPalabrasCadena {

    public int contarPalabras(String s) {
        if (s == null) throw new IllegalArgumentException("La cadena no puede ser nula");
        if (s.isBlank()) return 0;
        return contarPalabras(s.trim(), 0, 0);
    }

    public int contarPalabras(String s, int index, int contador) {
        if (index == s.length()) return contador + 1;

        if (s.charAt(index) == ' ' && s.charAt(index - 1) != ' ') {
            return contarPalabras(s, index + 1, contador + 1);
        }

        return contarPalabras(s, index + 1, contador);
    }

    public static void main(String[] args){
        ContarPalabrasCadena cp = new ContarPalabrasCadena();

        System.out.println("=== 'hola mundo java' ===");
        System.out.println("Palabras: " + cp.contarPalabras("hola mundo java"));

        System.out.println("\n=== 'recursividad' ===");
        System.out.println("Palabras: " + cp.contarPalabras("recursividad"));

        System.out.println("\n=== 'hola   mundo' ===");
        System.out.println("Palabras: " + cp.contarPalabras("hola   mundo"));

        System.out.println("\n=== '  hola mundo  ' ===");
        System.out.println("Palabras: " + cp.contarPalabras("  hola mundo  "));

        System.out.println("\n=== Cadena en blanco ===");
        System.out.println("Palabras: " + cp.contarPalabras("   "));

    }

}