package Examen;

public class ReemplazarCaracteres {

    public String reemplazar(String s, char viejo, char nuevo) {
        if (s == null) throw new IllegalArgumentException("La cadena no puede ser nula");
        if (s.isEmpty()) return s;
        return reemplazar(s, viejo, nuevo, 0);
    }

    public String reemplazar(String s, char viejo, char nuevo, int index) {
        if (index == s.length()) return "";

        char actual = s.charAt(index) == viejo ? nuevo : s.charAt(index);

        return actual + reemplazar(s, viejo, nuevo, index + 1);
    }

    public static void main(String[] args){
        ReemplazarCaracteres rc = new ReemplazarCaracteres();

        System.out.println("=== 'banana' reemplazar 'a' por 'o' ===");
        System.out.println("Resultado: " + rc.reemplazar("banana", 'a', 'o'));

        System.out.println("\n=== 'java' reemplazar 'a' por 'e' ===");
        System.out.println("Resultado: " + rc.reemplazar("java", 'a', 'e'));

        System.out.println("\n=== 'hola' reemplazar 'z' por 'x' ===");
        System.out.println("Resultado: " + rc.reemplazar("hola", 'z', 'x'));

        System.out.println("\n=== 'hola mundo' reemplazar ' ' por '_' ===");
        System.out.println("Resultado: " + rc.reemplazar("hola mundo", ' ', '_'));

        System.out.println("\n=== 'a' reemplazar 'a' por 'b' ===");
        System.out.println("Resultado: " + rc.reemplazar("a", 'a', 'b'));

        System.out.println("\n=== Cadena vacía ===");
        System.out.println("Resultado: '" + rc.reemplazar("", 'a', 'b') + "'");

    }
}