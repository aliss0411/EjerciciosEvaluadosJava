/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package notafinalalumno;

/**
 *
 * @author nitro5
 */
import java.util.Scanner;

public class NotaFinalAlumno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        
        //Le pedimos al ususario ingresar las tres notas parciales (nota 1)  
        System.out.println("Ingrese el parcial 1: ");
        double p1 = sc.nextDouble();
        System.out.println("Ingrese el parcial 2: ");
        double p2 = sc.nextDouble(); 
        System.out.println("Ingrese el parcial 3: ");
        double p3 = sc.nextDouble();
        
        //Le pedimos la nota del examen final (nota 2)
        System.out.println("Ingrese la nota del examen final: ");
        double examenFinal = sc.nextDouble();
        
        //Le pedimos la nota del trabajo ex-aula (nota 3)
        System.out.println("Ingrese la nota ex-aula: ");
        double aula = sc.nextDouble();
        
        //Formulas para calcular las notas 1,2 y 3
        double promedioP = (p1 + p2 + p3)/3;
        double notaF = (promedioP * 0.55) + (examenFinal * 0.30) + (aula * 0.15);
       
        System.out.printf("Su calificacion final de la materia logica computacional es: %.2f%n", notaF);
    }
    
}
