/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

//Alumno: JAIME ANTONIO ABREGO RAMIREZ
//Carnet: 098325

package coordenadascartesiano;

 import java.util.Scanner;

public class CoordenadasCartesiano {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese la coordenada X: ");
        double x = sc.nextDouble();
        
        System.out.println("Ingrese la coordenada Y: ");
        double y = sc.nextDouble();
        
        if (x == 0 && y == 0){
            System.out.println("El punto esta en el origen.");
        }else if (x == 0){
            System.out.println("El punto esta sobre el eje Y.");
        }else if(y == 0){
            System.out.println("El punto esta sobre el eje X.");
        }else if(x > 0 && y > 0){
            System.out.println("El punto esta en el primer cuadrante.");
        }else if(x < 0 && y > 0){
            System.out.println("El punto esta en el segundo cuadrante.");
        } else if (x < 0 && y < 0) {
            System.out.println("El punto está en el tercer cuadrante.");
        } else {
            System.out.println("El punto está en el cuarto cuadrante.");
        }
   
    } 
}
