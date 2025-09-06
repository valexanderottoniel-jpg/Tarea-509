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
public class NewMain1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EJERCICIO 4 ===");
        System.out.println("Contar números pares e impares");
        
        int[] numeros = new int[10];
        int pares = 0;
        int impares = 0;
        
        // Leer y contar simultáneamente
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            
            if (numeros[i] % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        
        // Mostrar solo los totales
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Total de números pares: " + pares);
        System.out.println("Total de números impares: " + impares);
        
        scanner.close();
    }
}