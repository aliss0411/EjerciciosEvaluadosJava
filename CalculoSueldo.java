/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculosueldo;

/**
 *
 * @author miche
 */
import java.util.Scanner;

public class CalculoSueldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el nombre del trabajador: ");
        String nombre = input.nextLine();

        System.out.print("Ingrese las horas trabajadas en la semana: ");
        double horas = input.nextDouble();

        System.out.print("Ingrese la clase de puesto (A, B, C o D): ");
        char clase = input.next().toUpperCase().charAt(0);

        double tarifaHora = 0.0;
        boolean claseValida = true;

        // Evaluación de la tarifa según la clase de puesto usando switch-case
        switch (clase) {
            case 'A':
                tarifaHora = 7.00;
                break;
            case 'B':
                tarifaHora = 8.50;
                break;
            case 'C':
                tarifaHora = 10.00;
                break;
            case 'D':
                tarifaHora = 12.50;
                break;
            default:
                claseValida = false;
                System.out.println("Error: La clase ingresada no es válida.");
                break;
        }

        // Si la clase es válida, se calcula e imprime el sueldo
        if (claseValida) {
            double sueldoSemanal = horas * tarifaHora;

            System.out.println("\n--- Datos del Empleado ---");
            System.out.println("Nombre: " + nombre);
            System.out.println("Clase de puesto: " + clase);
            System.out.println("Horas trabajadas: " + horas);
            System.out.println("Sueldo semanal: $" + sueldoSemanal);
        }
    }
}
