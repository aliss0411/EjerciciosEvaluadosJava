/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operacionnumeros;
import java.util.Scanner;
/**
 *
 * @author agomz
 */
public class OperacionNumeros {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        double num1 = input.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = input.nextDouble();

        if (num1 == num2) {
            double suma = num1 + num2;
            System.out.println("Los números son iguales. La suma es: " + suma);
        } else {
            double producto = num1 * num2;
            System.out.println("Los números son diferentes. El producto es: " + producto);
        }
    }
}
