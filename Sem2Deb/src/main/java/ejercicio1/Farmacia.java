/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;
import java.util.ArrayList;
import java.util.Scanner;

class Medicamento {
    String nombre;
    int stockActual;
    int stockMinimo;
    double precioUnitario;

    public Medicamento(String nombre, int stockActual, int stockMinimo, double precioUnitario) {
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.precioUnitario = precioUnitario;
    }

    public void mostrarDatos() {
        System.out.printf("Nombre: %-15s | Stock: %-5d | Min: %-5d | Precio: $%.2f%n", 
                          nombre, stockActual, stockMinimo, precioUnitario);
    }
}

public class Farmacia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Medicamento> inventario = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE FARMACIA ---");
            System.out.println("1. Registrar Medicamento");
            System.out.println("2. Ver stock bajo el minimo");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Actualizar stock (Venta)");
            System.out.println("5. Reporte General");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: "); String nom = sc.next();
                    System.out.print("Stock Actual: "); int sa = sc.nextInt();
                    System.out.print("Stock Minimo: "); int sm = sc.nextInt();
                    System.out.print("Precio Unitario: "); double p = sc.nextDouble();
                    inventario.add(new Medicamento(nom, sa, sm, p));
                    break;

                case 2:
                    System.out.println("\n--- MEDICAMENTOS EN ALERTA ---");
                    for (Medicamento m : inventario) {
                        if (m.stockActual < m.stockMinimo) m.mostrarDatos();
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Medicamento m : inventario) total += (m.stockActual * m.precioUnitario);
                    System.out.printf("El valor total del inventario es: $%.2f%n", total);
                    break;

                case 4:
                    System.out.print("Nombre del medicamento vendido: ");
                    String buscar = sc.next();
                    System.out.print("Cantidad vendida: ");
                    int cant = sc.nextInt();
                    boolean encontrado = false;
                    for (Medicamento m : inventario) {
                        if (m.nombre.equalsIgnoreCase(buscar)) {
                            if (m.stockActual >= cant) {
                                m.stockActual -= cant;
                                System.out.println("Venta realizada. Nuevo stock: " + m.stockActual);
                            } else {
                                System.out.println("Error: Stock insuficiente.");
                            }
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) System.out.println("Medicamento no encontrado.");
                    break;

                case 5:
                    System.out.println("\n--- REPORTE GENERAL ---");
                    for (Medicamento m : inventario) m.mostrarDatos();
                    break;
            }
        } while (opcion != 6);
    }
}