package Principiante;

public class ContarDigitos {
    public int contarDigitos(int n){
        n = Math.abs(n);
        if(n < 10) return 1;
        return 1 + contarDigitos(n/10);

    }

    public static void main(String[] args){
        ContarDigitos prueba = new ContarDigitos();
        System.out.println(prueba.contarDigitos(34565645));
    }
}
