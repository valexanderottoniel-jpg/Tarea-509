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
public class Tarea509 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EJERCICIO 1 ===");
        System.out.println("Ingrese 5 números:");
        
        int[] numeros = new int[5];
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        System.out.println("\nLos números ingresados son:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
        
        scanner.close();
    }
}