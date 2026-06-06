package Examen;

public class SumarPositivosVector {

    public int sumarPositivos(int[] arr){
        if(arr == null) throw new IllegalArgumentException("No se permite vector nulo");
        if(arr.length == 0 ) return 0;
        return sumarPositivos(arr,0);
    }

    public int sumarPositivos(int[] arr, int index){
        if(arr.length == index) return 0;
        if(arr[index]>0) return arr[index] + sumarPositivos(arr,index+1);
        return sumarPositivos(arr,index+1);
    }

    public static void main(String[] args){
        SumarPositivosVector prueba = new SumarPositivosVector();
        int[] vector = {-21,2,34,0,-34,1};
        System.out.println(prueba.sumarPositivos(vector));
    }
}
