/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class GestionEmpleados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero de empleados: ");
        int n = sc.nextInt();
        String[] cods = new String[n], noms = new String[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Codigo: "); cods[i] = sc.next();
            System.out.print("Nombre: "); noms[i] = sc.next();
        }
        
        System.out.print("\nIngrese codigo a buscar: ");
        String buscar = sc.next();
        for (int i = 0; i < n; i++) {
            if (cods[i].equals(buscar)) {
                System.out.println("Empleado: " + noms[i]);
                return;
            }
        }
        System.out.println("No encontrado.");
    }
}
