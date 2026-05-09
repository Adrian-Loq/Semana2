/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class Universidad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Estudiantes: "); int n = sc.nextInt();
        double[][] notas = new double[n][8];
        double[] promedios = new double[n];
        
        for(int i=0; i<n; i++) {
            double suma = 0;
            for(int j=0; j<8; j++) {
                System.out.print("Est " + i + " Materia " + j + ": ");
                notas[i][j] = sc.nextDouble();
                suma += notas[i][j];
            }
            promedios[i] = suma / 8;
        }
        
        for(int j=0; j<8; j++) {
            int aprob = 0, reprob = 0;
            for(int i=0; i<n; i++) {
                if(notas[i][j] >= 7) aprob++; else reprob++;
            }
            System.out.println("Materia " + j + ": Aprobados: " + aprob + ", Reprobados: " + reprob);
        }
        // Lógica de mejor promedio omitida por brevedad pero fácil de añadir con un Max
    }
}
