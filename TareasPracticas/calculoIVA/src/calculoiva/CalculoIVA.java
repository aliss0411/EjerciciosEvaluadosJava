/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculoiva;

/**
 *
 * @author nitro5
 */
import java.util.Scanner; 

public class CalculoIVA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Le pedimos los datos al usuario
        System.out.println("Ingrese el nombre del producto: ");
        String nombreP = sc.nextLine();
        System.out.println("Ingrese el precio del producto: ");
        double precioP = sc.nextDouble();
        
        double iva = precioP * 0.13;
        double total = precioP + iva;
        
        System.out.println("Nombre del producto: " + nombreP + ", Precio: " + precioP + 
                                                  ", IVA: " + iva + ", Total: " + total);
    }
    
}
