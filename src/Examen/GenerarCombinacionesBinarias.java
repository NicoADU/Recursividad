package Examen;

//Una ojeadita no está demás

public class GenerarCombinacionesBinarias {

    public void generarBinarios(int n){
        if(n < 0) throw new IllegalArgumentException("No se puede longitud negativa");
        if(n == 0) {System.out.println("Retorno vacío"); return;}
        generarBinarios(n,0,"");

    }

    public void generarBinarios(int n, int index, String combinacion){
        if(index == n){ System.out.println(combinacion); return; }

        //Rama de 0
        generarBinarios(n,index+1,combinacion + "0");

        //Rama de 1
        generarBinarios(n,index+1, combinacion + "1");
    }

    public static void main(String[] args) {
        GenerarCombinacionesBinarias prueba = new GenerarCombinacionesBinarias();
        prueba.generarBinarios(4);
    }

}
