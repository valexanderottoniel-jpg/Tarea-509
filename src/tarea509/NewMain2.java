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
public class NewMain2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== EJERCICIO 2 ===");
        System.out.println("Vector de 8 enteros");
        
       
        int[] vector = new int[8];
        
      
        System.out.println("Ingrese 8 números enteros:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vector[i] = scanner.nextInt();
        }
        
     
        System.out.println("\nVector ingresado:");
        for (int i = 0; i < 8; i++) {
            System.out.println("Posición " + i + ": " + vector[i]);
        }
        
   
        boolean continuar = true;
        while (continuar) {
            System.out.print("\nIngrese el número a buscar: ");
            int numeroBuscado = scanner.nextInt();
            
            boolean encontrado = false;
            int posicion = -1;
            
         
            for (int i = 0; i < 8; i++) {
                if (vector[i] == numeroBuscado) {
                    encontrado = true;
                    posicion = i;
                    break; 
                }
            }
            

            if (encontrado) {
                System.out.println("✓ El número " + numeroBuscado + " se encuentra en la posición " + posicion);
            } else {
                System.out.println("✗ El número " + numeroBuscado + " no se encuentra en el vector");
            }
            

            System.out.print("¿Desea buscar otro número? (s/n): ");
            char respuesta = scanner.next().charAt(0);
            continuar = (respuesta == 's' || respuesta == 'S');
        }
        
        System.out.println("¡Búsqueda finalizada!");
        scanner.close();
    }
}