/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arearectangulo;
import java.util.Scanner;
/**
 *
 * @author agomz
 */
public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese la base del rectángulo: ");
        double base = input.nextDouble();

        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = input.nextDouble();

        double area = base * altura;

        System.out.println("El área del rectángulo es: " + area);
    }
}