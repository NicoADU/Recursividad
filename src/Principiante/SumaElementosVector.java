
package Principiante;
import java.util.Arrays;

public class SumaElementosVector {

    public int sumaElementos(int[] arr){
        return sumaElementos(arr,0);
    }

    public int sumaElementos(int[] arr,int index){
        if(index == arr.length) return 0;
        return arr[index] + sumaElementos(arr, index +1);
    }

    public static void main(String[] args){
        SumaElementosVector prueba = new SumaElementosVector();
        int[] arreglo = new int[5];
        arreglo[0] = 1;
        arreglo[1] = 46;
        arreglo[2] = 1;
        arreglo[3] = 1;
        arreglo[4] = 1;
        System.out.println(prueba.sumaElementos(arreglo));
    }
}
