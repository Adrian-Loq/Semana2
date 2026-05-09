/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;
import java.util.ArrayList;

public class InterseccionCedulas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el numero de estudiantes (N): ");
        int n = sc.nextInt();

        String[] mate = llenarVector(n, "MATEMATICA", sc);
        String[] ingles = llenarVector(n, "INGLES", sc);
        ArrayList<String> ambos = encontrarReprobadosEnAmbas(mate, ingles);

        imprimirVector("Reprobados Matematica", mate);
        imprimirVector("Reprobados Ingles", ingles);
        System.out.println("Reprobados en AMBAS materias: " + ambos);
    }

    public static String[] llenarVector(int n, String materia, Scanner sc) {
        String[] v = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Cedula reprobado en " + materia + " (" + (i+1) + "): ");
            v[i] = sc.next();
        }
        return v;
    }

    public static ArrayList<String> encontrarReprobadosEnAmbas(String[] v1, String[] v2) {
        ArrayList<String> resultado = new ArrayList<>();
        for (String c1 : v1) {
            for (String c2 : v2) {
                if (c1.equals(c2)) resultado.add(c1);
            }
        }
        return resultado;
    }

    public static void imprimirVector(String titulo, String[] v) {
        System.out.print(titulo + ": [ ");
        for (String s : v) System.out.print(s + " ");
        System.out.println("]");
    }
}
