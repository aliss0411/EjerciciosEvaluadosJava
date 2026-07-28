/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package converciondeeurosdolares;

/**
 *
 * @author nitro5
 */

import java.util.Scanner;

public class ConvercionDeEurosDolares {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cantidad en dolares: ");
        int D = sc.nextInt();
        double E = D * 1.14;
        System.out.printf("Euros: $%.2f%n", E);
    }
    
}
