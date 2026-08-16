/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcularhipotenusa;
import java.util.Scanner;
/**
 *
 * @author agomz
 */
public class CalcularHipotenusa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el primer cateto: ");
        double a = input.nextDouble();

        System.out.print("Ingrese el segundo cateto: ");
        double b = input.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        System.out.println("La hipotenusa del triángulo es: " + hipotenusa);
    }
}
