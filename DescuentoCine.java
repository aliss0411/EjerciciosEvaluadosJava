/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package descuentocine;

/**
 *
 * @author miche
 */
import java.util.Scanner;

public class DescuentoCine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese la edad de la persona: ");
        int edad = input.nextInt();

        System.out.print("Ingrese el precio base del boleto: ");
        double precioBase = input.nextDouble();

        double precioFinal;

        // Evaluación de descuento (mayores de 60 años o menores de 18 años)
        if (edad > 60 || edad < 18) {
            precioFinal = precioBase * 0.50; // Se aplica el 50% de descuento
        } else {
            precioFinal = precioBase; // Pagan el monto completo
        }

        // Salida de resultados
        System.out.println("El total a pagar por la entrada es: $" + precioFinal);
    }
}
