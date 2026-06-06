package Examen;

public class ContarParentesis {
    public boolean contarParentesis(String p){
        if(p == null) throw new IllegalArgumentException("No se puede nulos");
        if(p.isEmpty()) return true;
        return contarParentesis(p,0,0);
    }

    public boolean contarParentesis(String p, int index, int total){
        if(index == p.length() && total == 0) return true;
        if(index == p.length()) return false;
        if(p.charAt(index) == '(') {total++;}
        if(p.charAt(index) == ')'){total--;}
        return contarParentesis(p,index+1,total);
    }

    public static void main(String[] args){
        ContarParentesis prueba = new ContarParentesis();
        System.out.println(prueba.contarParentesis("(()"));
        System.out.println(prueba.contarParentesis("(())"));
    }
}
