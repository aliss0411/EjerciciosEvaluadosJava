/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

//Alumno: JAIME ANTONIO ABREGO RAMIREZ
//Carnet: 098325

package parimparnumeroentero;

import java.util.Scanner;

public class ParImparNumeroEntero {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
        System.out.println("Ingrese un numero entero: ");
        int numero = sc.nextInt();
        
        if (numero % 2 == 0){
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
    }
    
}
