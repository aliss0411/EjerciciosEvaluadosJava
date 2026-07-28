/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package notasdeexamen;

/**
 *
 * @author nitro5
 */
import java.util.Scanner;

public class NotasDeExamen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Primer nota: ");
        double ntUno = sc.nextDouble();
        System.out.println("Segunda nota: ");
        double ntDos = sc.nextDouble();
        System.out.println("Tercer nota: ");
        double ntTres = sc.nextDouble();
        
        double media = (ntUno + ntDos + ntTres)/3;
        System.out.printf("La nota media es: %.2f%n", media);
    }
    
}
