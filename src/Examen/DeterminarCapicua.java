package Examen;

public class DeterminarCapicua {

    public int invertir(int n){
        if(n < 10) return n;
        return invertir(n,0);
    }

    public int invertir(int n, int acumulado) {
        if(n == 0) return acumulado;
        int ultimoDigito = n%10;
        acumulado = acumulado * 10 + ultimoDigito;
        return invertir(n/10,acumulado);
    }

    public boolean esCapicua(int n){
        int inverso = invertir(n);
        return inverso == n;
    }

    public static void main(String[] args){
        DeterminarCapicua prueba = new DeterminarCapicua();
        System.out.println(prueba.esCapicua(313));
        System.out.println(prueba.esCapicua(255));
    }


}



