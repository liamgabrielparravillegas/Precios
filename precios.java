import java.util.Scanner;
public class precios{
    
    public static void main (String[]args){
        Scanner sc= new Scanner(System.in);
        
        System.out.println("*********BIENVENIDO AL ALMACEN*********");
        
        final double descuento = .10;
         System.out.println("Ingresa el precio del articulo 1");
         double producto1 = sc.nextDouble();
         System.out.println("Ingresa el precio del articulo 2");
         double producto2 = sc.nextDouble();
         System.out.println("Ingresa el precio del articulo 3");
         double producto3 = sc.nextDouble();
         System.out.println("Ingresa el precio del articulo 4");
         double producto4 = sc.nextDouble();
         System.out.println("Ingresa el precio del articulo 5");
         double producto5 = sc.nextDouble();
        double total_bruto = producto1 + producto2 + producto3 + producto4 + producto5 * .90;

        System.out.println("El Total es"+total_bruto);

    }
}