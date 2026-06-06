package Medio;


public class SumasSucesivas {


    public int sumasSucesivas(int a, int b){
        if(b == 0) return 0;

        if(b < 0) return -sumasSucesivas(a,-b);

        return a+sumasSucesivas(a,b-1);
    }

    public static void main(String[] args){
        SumasSucesivas prueba = new SumasSucesivas();
        System.out.println(prueba.sumasSucesivas(-4,-3));

    }

}
