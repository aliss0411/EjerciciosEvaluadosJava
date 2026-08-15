/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

//Alumno: JAIME ANTONIO ABREGO RAMIREZ
//Carnet: 098325

package numerosprimos;

import java.util.Scanner;

public class NumerosPrimos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
       System.out.print("Cuantos numeros primos desea imprimir: ");
        int cantidad = sc.nextInt();

        int contador = 0;
        int numero = 3;                 //podria utlizar el 2 porque tambien es un numero primo
                                        //pero se inicializo con el tres porque es mas complejo
        while (contador < cantidad) {
            boolean primo = true;
            // validación directamente en el bloque
            for (int i = 2; i <= Math.sqrt(numero); i++) {  //utilizamos math 
                if (numero % i == 0) {                      //para sacar la raiz cudrada
                    primo = false;                          //del numero evaluado
                    break;
                }
            }

            if (primo) {
                System.out.println(numero);
                contador++;
            }
            numero++;
        }
    }
}