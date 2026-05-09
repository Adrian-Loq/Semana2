/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

import java.util.Scanner;

public class Eficiencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N: "); int n = sc.nextInt();
        
        for(int i=0; i<n; i++) {
            System.out.print("Codigo: "); String c = sc.next();
            System.out.print("Ausencia: "); int h = sc.nextInt();
            System.out.print("Defectuosos: "); int d = sc.nextInt();
            System.out.print("Producidos: "); int p = sc.nextInt();
            
            boolean c1 = h <= 3, c2 = d < 300, c3 = p > 10000;
            int g = 5;
            if(c1 && c2 && c3) g = 20;
            else if(c2 && c3) g = 15;
            else if(c1 && c3) g = 13;
            else if(c1 && c2) g = 12;
            else if(c3) g = 9;
            else if(c2) g = 8;
            else if(c1) g = 7;
            
            System.out.println("Operario " + c + " - Grado: " + g);
        }
    }
}