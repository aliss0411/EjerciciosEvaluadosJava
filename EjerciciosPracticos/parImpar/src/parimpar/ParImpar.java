/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parimpar;

/**
 *
 * @author nitro5
 */

import java.util.Scanner;

public class ParImpar {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese un numero: ");
        int num = sc.nextInt();
        
        if (num % 2 == 0){
            System.out.println(num + "es par.");
        } else{
            System.out.println(num + "es impar.");
        }
    }
}
