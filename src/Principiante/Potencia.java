package Principiante;

public class Potencia {

    public int potencia(int base, int exponente){
        if(base == 0 && exponente == 0) throw new RuntimeException("Indeterminación matemática");
        if(exponente == 0) return 1;
        return base * potencia(base,exponente-1);

    }

    public static void main(String[] args){
        Potencia prueba = new Potencia();
        System.out.println(prueba.potencia(2,6));
    }
}
