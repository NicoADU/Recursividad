package Principiante;

public class Factorial {

    public int factorial(int n){
        if(n < 0) return -1;
        if(n == 0 || n == 1) return 1;
        else{
            return n * factorial(n-1);
        }
    }

    public static void main(String[] args){
        Factorial prueba = new Factorial();
        System.out.println(prueba.factorial(10));
    }
}
