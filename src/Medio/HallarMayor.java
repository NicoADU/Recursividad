package Medio;

public class HallarMayor {

    public int hallarMayor(int[] arr){
        return hallarMayor(arr,0,arr[0]);
    }

    public int hallarMayor(int[] arr, int index,int mayor){
        if(index == arr.length) return mayor;
        if(mayor < arr[index]) mayor = arr[index];
        return hallarMayor(arr, index+1, mayor);
    }

    public static void main(String[] args){
        HallarMayor prueba = new HallarMayor();
        int[] arreglo = new int[5];
        arreglo[0] = -1000;
        arreglo[1] = -56;
        arreglo[2] = -46;
        arreglo[3] = -32;
        arreglo[4] = -2222;
        System.out.println(prueba.hallarMayor(arreglo));
    }
}
