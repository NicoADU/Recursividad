package Principiante;

public class SumaNaturales {
    public int sumaNaturales(int n){
        if(n < 0) return -1;
        if(n == 0) return 0;
        return n + sumaNaturales(n-1);
    }

    public static void main(String[] args) {
        SumaNaturales prueba = new SumaNaturales();

        System.out.println(prueba.sumaNaturales(5));
    }
}
