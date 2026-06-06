package Examen;

public class ContarCeros {

    public int contarCeros(int n){
        if(n == 0) return 1;
        if(n < 10) return 0;
        if(n%10 == 0) return 1 + contarCeros(n/10);
        return contarCeros(n/10);
    }

    public static void main(String[] args){
        ContarCeros prueba = new ContarCeros();
        System.out.println(prueba.contarCeros(100));
        System.out.println(prueba.contarCeros(243));
        System.out.println(prueba.contarCeros(1001000));
    }
}
