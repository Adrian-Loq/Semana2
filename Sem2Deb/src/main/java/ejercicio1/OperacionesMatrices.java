/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class OperacionesMatrices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Filas (M): "); int m = sc.nextInt();
        System.out.print("Columnas (N): "); int n = sc.nextInt();

        int[][] A = generarMatriz(m, n);
        int[][] B = generarMatriz(m, n);

        System.out.println("Matriz A:"); imprimirMatriz(A);
        System.out.println("Matriz B:"); imprimirMatriz(B);

        System.out.println("1.Sumar 2.Restar 3.Multiplicar 4.Trasponer A");
        int op = sc.nextInt();

        switch(op) {
            case 1 -> imprimirMatriz(sumar(A, B));
            case 2 -> imprimirMatriz(restar(A, B));
            case 4 -> imprimirMatriz(trasponer(A));
            default -> System.out.println("Opción no válida o multiplicación requiere matrices compatibles.");
        }
    }

    public static int[][] generarMatriz(int f, int c) {
        int[][] m = new int[f][c];
        for (int i=0; i<f; i++) for (int j=0; j<c; j++) m[i][j] = (int)(Math.random()*10);
        return m;
    }

    public static void imprimirMatriz(int[][] m) {
        for (int[] fila : m) {
            for (int val : fila) System.out.print(val + "\t");
            System.out.println();
        }
    }

    public static int[][] sumar(int[][] a, int[][] b) {
        int[][] res = new int[a.length][a[0].length];
        for(int i=0; i<a.length; i++) for(int j=0; j<a[0].length; j++) res[i][j] = a[i][j] + b[i][j];
        return res;
    }

    public static int[][] trasponer(int[][] a) {
        int[][] res = new int[a[0].length][a.length];
        for(int i=0; i<a.length; i++) for(int j=0; j<a[0].length; j++) res[j][i] = a[i][j];
        return res;
    }
    
    public static int[][] restar(int[][] a, int[][] b) {
        int[][] res = new int[a.length][a[0].length];
        for(int i=0; i<a.length; i++) for(int j=0; j<a[0].length; j++) res[i][j] = a[i][j] - b[i][j];
        return res;
    }
}
