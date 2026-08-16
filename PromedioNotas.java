/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promedionotas;

/**
 *
 * @author miche
 */
import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de la cantidad total de alumnos
        System.out.print("Ingrese la cantidad de alumnos: ");
        int totalAlumnos = input.nextInt();

        double sumaNotas = 0.0;

        // Bucle for para solicitar la nota de cada estudiante
        for (int i = 1; i <= totalAlumnos; i++) {
            System.out.print("Ingrese la nota del alumno " + i + ": ");
            double nota = input.nextDouble();
            sumaNotas += nota; // Equivale a: sumaNotas = sumaNotas + nota
        }

        // Cálculo e impresión del promedio
        double promedio = sumaNotas / totalAlumnos;

        System.out.println("\n--- Resultados ---");
        System.out.println("Cantidad de alumnos: " + totalAlumnos);
        System.out.println("Nota promedio del grupo: " + promedio);
    }
}