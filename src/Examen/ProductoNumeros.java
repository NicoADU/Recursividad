package Examen;

public class ProductoNumeros {
    public int productoNumeros(int n){
        if(n <= 0) throw new IllegalArgumentException("Solo se permiten naturales");
        if(n == 1) return 1;
        return n * productoNumeros(n-1);
    }

    public static void main(String[] args){
        ProductoNumeros prueba = new ProductoNumeros();
        System.out.println(prueba.productoNumeros(10));
        System.out.println(prueba.productoNumeros(4));
        System.out.println(prueba.productoNumeros(6));
    }
}
