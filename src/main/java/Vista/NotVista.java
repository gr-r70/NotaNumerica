/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.util.Scanner;

public class NotVista {
     private final Scanner scanner;
    
    public NotVista() {
        scanner = new Scanner(System.in);
    }
    public int pedirNota() {
        
        System.out.println("Ingrese una nota numerica entre 0-10:");
        return scanner.nextInt();    
    }
    public void mostrarNota(String num1) {
        System.out.println("-------------------------");
        System.out.println("El número que elegiste es: " + num1);
        System.out.println("-------------------------");
    }
}
