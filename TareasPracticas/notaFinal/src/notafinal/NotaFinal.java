/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package notafinal;

/**
 *
 * @author nitro5
 */
import java.util.Scanner;

public class NotaFinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Le pedimos al ususario ingresar las notas del estudiante 
        System.out.println("Ingrese la nota del parcial 1: ");
        double nota1 = sc.nextDouble();
        System.out.println("Ingrese la nota del parcial 2: ");
        double nota2 = sc.nextDouble(); 
        System.out.println("Ingrese la nota del parcial 3: ");
        double nota3 = sc.nextDouble();
        System.out.println("Ingrese la nota final de las tareas: ");
        double tarea = sc.nextDouble();
        
        //Hacemos la formula para calcular la notaFinal
        double notaFinal = (nota1 * 0.20) + (nota2 * 0.25) + (nota3 * 0.40) + (tarea * 0.15); 
        
        System.out.printf("La nota final del ciclo es: %.2f%n", notaFinal);
    }
    
}
