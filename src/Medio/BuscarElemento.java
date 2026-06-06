package Medio;

public class BuscarElemento {

    public boolean buscarElemento(int elemento, int[] arr){
        return buscarElemento(elemento,arr,0);
    }
    public boolean buscarElemento(int elemento, int[] arr, int index){
        if(index == arr.length) return false;
        if(elemento == arr[index]) return true;
        else{
            return buscarElemento(elemento, arr,index+1);
        }
    }

    public static void main(String[] args){
        BuscarElemento prueba = new BuscarElemento();
        int[] arreglo = new int[5];
        arreglo[0] = 12;
        arreglo[1] = 67;
        arreglo[2] = 46;
        arreglo[3] = 13;
        arreglo[4] = 1;
        System.out.println(prueba.buscarElemento(24,arreglo));
        System.out.println(prueba.buscarElemento(13,arreglo));
    }
}
