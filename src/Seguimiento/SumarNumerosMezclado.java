package Seguimiento;

public class SumarNumerosMezclado {

    public int sumaNumeros(String texto) {
        if (texto == null) throw new IllegalArgumentException("La cadena no puede ser nula");
        return sumaNumeros(texto, 0);
    }

    public int sumaNumeros(String texto, int index) {
        if (index == texto.length()) return 0;

        char actual = texto.charAt(index);

        int valor = Character.isDigit(actual) ? Character.getNumericValue(actual) : 0;

        return valor + sumaNumeros(texto, index + 1);
    }

    public static void main(String[] args){
        SumarNumerosMezclado prueba = new SumarNumerosMezclado();
        System.out.println(prueba.sumaNumeros("132gh3gh32"));
        System.out.println(prueba.sumaNumeros("37837fffr"));
        System.out.println(prueba.sumaNumeros("484847fncr"));
        System.out.println(prueba.sumaNumeros("bnbj373m445m896"));
        System.out.println(prueba.sumaNumeros("locura123456789"));
    }

}