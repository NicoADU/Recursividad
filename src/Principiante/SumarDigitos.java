package Principiante;

public class SumarDigitos {

    public int sumarDigitos(int n){
        n = Math.abs(n);
        if(n == 0) return 0;
        return n%10 + sumarDigitos(n/10);
    }

    public static void main(String[] args){
        SumarDigitos prueba = new SumarDigitos();
        System.out.println(prueba.sumarDigitos(456345));
    }



}
