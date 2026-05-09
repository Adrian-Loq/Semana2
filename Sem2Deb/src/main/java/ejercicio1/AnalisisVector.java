/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;
import java.util.Random;

public class AnalisisVector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[20];
        Random rand = new Random();

        System.out.print("Vector Original: ");
        for (int i = 0; i < 20; i++) {
            original[i] = rand.nextInt(100);
            System.out.print(original[i] + " ");
        }

        // a. Buscar posición
        System.out.print("\nIngrese numero a buscar: ");
        int num = sc.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < 20; i++) {
            if (original[i] == num) {
                System.out.println("Encontrado en posicion: " + i);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No se encontro el numero.");

        // b. Vector de índices impares
        int[] impares = new int[10];
        System.out.print("Vector índices impares: ");
        int c = 0;
        for (int i = 1; i < 20; i += 2) {
            impares[c] = original[i];
            System.out.print(impares[c] + " ");
            c++;
        }

        // c. Mayores a 20 en el segundo vector
        int cont = 0;
        for (int x : impares) if (x > 20) cont++;
        System.out.println("\nElementos mayores a 20 en el segundo vector: " + cont);
    }
}
