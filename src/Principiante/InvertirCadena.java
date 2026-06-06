package Principiante;

public class InvertirCadena{

    public int invertirNumero(int n){
        return invertirNumero(n,0);
    }

    private int invertirNumero(int n, int resultado){
        if(n == 0) return resultado;

        resultado = resultado * 10 + (n % 10);

        return invertirNumero(n / 10, resultado);
    }

    public String invertirTexto(String p){
        if(p.isEmpty() || p.length() == 1) return p;
        else{
            //p.substring(1) crea una nueva cadena omitiendo el primer caracter
            //p.charAt(0) obtiene el primer caracter y se inserta al final
            return invertirTexto(p.substring(1)) + p.charAt(0);
        }
    }

    public static void main(String[] args){
        InvertirCadena prueba = new InvertirCadena();
        System.out.println(prueba.invertirTexto("otcerroC"));
        System.out.println(prueba.invertirNumero(234));
    }

}
