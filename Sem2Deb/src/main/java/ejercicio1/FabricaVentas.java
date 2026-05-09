/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class FabricaVentas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N Articulos: "); int n = sc.nextInt();
        System.out.print("M Sucursales: "); int m = sc.nextInt();
        
        double[][] precios = new double[n][m];
        int[][] cantidades = new int[n][m];
        
        System.out.println("Ingrese precios:");
        for(int i=0; i<n; i++) for(int j=0; j<m; j++) precios[i][j] = sc.nextDouble();
        
        System.out.println("Ingrese cantidades vendidas:");
        for(int i=0; i<n; i++) for(int j=0; j<m; j++) cantidades[i][j] = sc.nextInt();
        
        for(int i=0; i<n; i++) {
            double totalArt = 0;
            for(int j=0; j<m; j++) totalArt += precios[i][j] * cantidades[i][j];
            System.out.println("Venta total Articulo " + i + ": " + totalArt);
        }
        
        for(int j=0; j<m; j++) {
            double totalSuc = 0;
            for(int i=0; i<n; i++) totalSuc += precios[i][j] * cantidades[i][j];
            System.out.println("Venta total Sucursal " + j + ": " + totalSuc);
        }
    }
}