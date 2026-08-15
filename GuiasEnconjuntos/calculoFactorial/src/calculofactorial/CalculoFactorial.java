/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

//Alumno: JAIME ANTONIO ABREGO RAMIREZ
//Carnet: 098325

package calculofactorial;

import java.util.Scanner;

public class CalculoFactorial {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
        System.out.println("Ingrese un numero entero: ");
        int numeroEntero = sc.nextInt();
        
        long factorial = 1;
        for(int i = 1; i <= numeroEntero; i++){
            factorial *= i;
        }
        
        System.out.println("El factorial de " + numeroEntero + " es: " + factorial);
    }
    
}
