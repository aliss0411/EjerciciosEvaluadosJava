/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package volumendecubo;

/**
 *
 * @author nitro5
 */
import java.util.Scanner;
public class VolumenDeCubo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese los datos de un cubo: ");
        double lado = sc.nextDouble();
        double volumen = Math.pow(lado, 3); 
        System.out.printf("Su voluimen es: %.2f%n", volumen);
    }
    
}
