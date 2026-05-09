/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class ConsolidadoVentas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Vendedores (N): "); int n = sc.nextInt();
        System.out.print("Anos (M): "); int m = sc.nextInt();
        double[][] v = new double[n][m];
        double totalEmpresa = 0;
        
        for(int i=0; i<n; i++) {
            double sumaVend = 0;
            for(int j=0; j<m; j++) {
                System.out.print("Vend " + i + " Ano " + j + ": ");
                v[i][j] = sc.nextDouble();
                sumaVend += v[i][j];
            }
            System.out.println("Total Vendedor " + i + ": " + sumaVend);
            totalEmpresa += sumaVend;
        }
        
        for(int j=0; j<m; j++) {
            double sumaAño = 0;
            for(int i=0; i<n; i++) sumaAño += v[i][j];
            System.out.println("Total Ano " + j + ": " + sumaAño);
        }
        System.out.println("Venta Total Empresa: " + totalEmpresa);
    }
}
