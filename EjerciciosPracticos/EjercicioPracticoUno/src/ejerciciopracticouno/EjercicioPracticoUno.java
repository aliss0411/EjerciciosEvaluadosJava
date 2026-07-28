/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciopracticouno;

/**
 *
 * @author nitro5
 */
import java.util.Scanner;

public class EjercicioPracticoUno {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Precio: ");
         double p = sc.nextDouble();
         double iva = p * 0.13; 
         System.out.printf("IVA: $%.2f%n", iva);
        
    }
    
}
