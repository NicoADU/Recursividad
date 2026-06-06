package Medio;

public class VerificarPalindromo {

    public boolean verificarPalindromo(String p){
        return verificarPalindromo(p,0, p.length()-1);
    }

    public boolean verificarPalindromo(String p, int inicio, int fin){
        if(inicio >= fin) return true;
        if(p.charAt(inicio) != p.charAt(fin)) return false;

        return verificarPalindromo(p,inicio+1,fin-1);

    }

    public static void main(String[] args){
        VerificarPalindromo prueba = new VerificarPalindromo();
        System.out.println(prueba.verificarPalindromo("anitalavalatina"));
    }
}
