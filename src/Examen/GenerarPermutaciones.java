package Examen;

public class GenerarPermutaciones {

    public void generarPermutaciones(String p) {
        if (p == null) throw new IllegalArgumentException("No se permite cadena nula");
        if (p.isEmpty()) {
            System.out.println("(cadena vacía)");
            return;
        }
        generarPermutaciones(p, 0);
    }

    public void generarPermutaciones(String p, int index) {
        if (index == p.length()) {
            System.out.println(p);
            return;
        }


        for (int i = index; i < p.length(); i++) {
            String intercambiada = intercambiar(p, index, i);
            generarPermutaciones(intercambiada, index + 1);
        }
    }

    private String intercambiar(String p, int i, int j) {
        char[] chars = p.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }

    public static void main(String[] args){
        GenerarPermutaciones gp = new GenerarPermutaciones();


        System.out.println("=== Permutaciones de 'A' ===");
        gp.generarPermutaciones("A");


        System.out.println("\n=== Permutaciones de 'AB' ===");
        gp.generarPermutaciones("AB");


        System.out.println("\n=== Permutaciones de 'ABC' ===");
        gp.generarPermutaciones("ABC");


        System.out.println("\n=== Cadena vacía ===");
        gp.generarPermutaciones("");
    }

}

