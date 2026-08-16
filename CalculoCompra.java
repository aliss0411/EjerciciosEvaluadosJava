/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculocompra;

/**
 *
 * @author miche
 */
import java.util.Scanner;

public class CalculoCompra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el nombre del cliente: ");
        String cliente = input.nextLine();

        System.out.print("Ingrese el valor de la compra: ");
        double valorCompra = input.nextDouble();

        double descuento = 0.0;

        // Evaluación de descuentos
        if (valorCompra > 150.00) {
            descuento = 0.10; // 10% de descuento
        } else if (valorCompra > 75.00) {
            descuento = 0.05; // 5% de descuento
        } else {
            descuento = 0.00; // Sin descuento
        }

        double montoPagar = valorCompra - (valorCompra * descuento);

        // Salida de resultados
        System.out.println("\n--- Resumen de la Compra ---");
        System.out.println("Cliente: " + cliente);
        System.out.println("Valor de la compra: $" + valorCompra);
        System.out.println("Monto real a pagar: $" + montoPagar);
    }
}