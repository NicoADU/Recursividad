package Examen;

public class ContarOcurrencias {

    public int contarOcurrencias(String texto, String subcadena) {
        if (texto == null || subcadena == null)
            throw new IllegalArgumentException("No se permiten cadenas nulas");
        if (subcadena.isEmpty()) return 0;
        return contarOcurrencias(texto, subcadena, 0);
    }

    public int contarOcurrencias(String texto, String subcadena, int index) {
        if (index > texto.length() - subcadena.length()) return 0;

        int encontrada = 0;
        if (texto.startsWith(subcadena, index)) {
            encontrada = 1;
        }

        return encontrada + contarOcurrencias(texto, subcadena, index + 1);
    }

    public static void main(String[] args){
        ContarOcurrencias co = new ContarOcurrencias();


        System.out.println("=== 'abcabc' contiene 'abc' ===");
        System.out.println("Ocurrencias: " + co.contarOcurrencias("abcabc", "abc")); // 2


        System.out.println("\n=== 'aaaa' contiene 'aa' ===");
        System.out.println("Ocurrencias: " + co.contarOcurrencias("aaaa", "aa")); // 3


        System.out.println("\n=== 'hola mundo' contiene 'xyz' ===");
        System.out.println("Ocurrencias: " + co.contarOcurrencias("hola mundo", "xyz")); // 0


        System.out.println("\n=== 'java' contiene 'java' ===");
        System.out.println("Ocurrencias: " + co.contarOcurrencias("java", "java")); // 1


        System.out.println("\n=== Subcadena vacía ===");
        System.out.println("Ocurrencias: " + co.contarOcurrencias("hola", "")); // 0

    }
}