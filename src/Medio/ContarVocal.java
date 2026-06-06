package Medio;

public class ContarVocal {
    public int contarVocal(String p){
        return contarVocal(p,0);
    }

    public int contarVocal(String p, int index){
        if(index == p.length()) return 0;

        char c = Character.toLowerCase(p.charAt(index));

        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') return 1 + contarVocal(p,index+1);
        return contarVocal(p,index+1);
    }

    public static void main(String[] args){
        ContarVocal prueba = new ContarVocal();
        System.out.println(prueba.contarVocal("Vocalista"));
    }
}
