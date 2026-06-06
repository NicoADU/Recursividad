package Medio;

public class ContarValor {

    public int contarValor(int elemento, int[] arr) {
        return contarValor(elemento, arr, 0);
    }

    public int contarValor(int elemento, int[] arr, int index) {
        if (index == arr.length) return 0;
        if (elemento == arr[index]) {
            return 1 + contarValor(elemento, arr, index + 1);
        } else {

            return contarValor(elemento, arr, index + 1);
        }
    }

    public int contarCadena(String elemento, String[] arr) {
        return contarCadena(elemento, arr,0);
    }

    public int contarCadena(String elemento, String[] arr, int indice) {
        if (indice == arr.length) return 0;
        if (elemento.equals(arr[indice])) {

            return 1 + contarCadena(elemento, arr, indice +1);
        }
        else{

            return contarCadena(elemento, arr, indice +1);
        }
    }

    public static void main(String[] args){
        ContarValor prueba = new ContarValor();
        int[] arreglo = new int[5];
        arreglo[0] = 1;
        arreglo[1] = 1;
        arreglo[2] = 46;
        arreglo[3] = 1;
        arreglo[4] = 1;
        System.out.println(prueba.contarValor(1,arreglo));
        String[] texto = new String[5];
        texto[0] = "hola";
        texto[1] = "hola";
        texto[2] = "hola";
        texto[3] = "hola";
        texto[4] = "adios";
        System.out.println(prueba.contarCadena("adios", texto));
    }

}
