/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculorenta;
import java.util.Scanner;
/**
 *
 * @author agomz
 */
public class CalculoRenta {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el sueldo mensual del empleado ($): ");
        double sueldo = input.nextDouble();

        double renta = 0.0;

        // Estructura condicional según la tabla de retención mensual
        if (sueldo <= 472.00) {
            System.out.println("El sueldo está exento de renta.");
            renta = 0.0;
        } else if (sueldo <= 895.24) {
            renta = ((sueldo - 472.00) * 0.10) + 17.67;
        } else if (sueldo <= 2038.10) {
            renta = ((sueldo - 895.24) * 0.20) + 60.00;
        } else {
            renta = ((sueldo - 2038.10) * 0.30) + 288.57;
        }

        double sueldoNeto = sueldo - renta;

        System.out.println("\n--- Resumen de Pago ---");
        System.out.println("Sueldo bruto: $" + sueldo);
        System.out.println("Descuento de Renta: $" + renta);
        System.out.println("Sueldo total a recibir: $" + sueldoNeto);
    }
}
