/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea509;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EJERCICIO 3 ===");
        System.out.println("Vector de 6 enteros en orden inverso");
        
        int[] vector = new int[6];
        
        System.out.println("Ingrese 6 números enteros:");
        for (int i = 0; i < 6; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vector[i] = scanner.nextInt();
        }
        
        System.out.println("\nVector en orden normal:");
        for (int i = 0; i < 6; i++) {
            System.out.println("Posición " + i + ": " + vector[i]);
        }
        
        System.out.println("\nVector en orden inverso:");
        for (int i = 5; i >= 0; i--) {
            System.out.println("Posición " + i + ": " + vector[i]);
        }
        
        scanner.close();
    }
}
