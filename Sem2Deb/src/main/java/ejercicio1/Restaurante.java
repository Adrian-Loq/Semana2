/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;
import java.util.ArrayList;
import java.util.Scanner;

class Pedido {
    String cliente;
    String plato;
    int cantidad;
    double precioUnitario;

    public Pedido(String cliente, String plato, int cantidad, double precioUnitario) {
        this.cliente = cliente;
        this.plato = plato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    // Punto b y c: Calcular total con descuento del 10% si supera los 50 USD
    public double calcularTotalFinal() {
        double subtotal = cantidad * precioUnitario;
        if (subtotal > 50) {
            return subtotal * 0.90; // Aplica el 10% de descuento
        }
        return subtotal;
    }

    public void mostrarPedido() {
        double total = calcularTotalFinal();
        double subtotal = cantidad * precioUnitario;
        System.out.printf("Cliente: %-12s | Plato: %-12s | Cant: %-3d | Total: $%.2f", 
                          cliente, plato, cantidad, total);
        if (subtotal > 50) System.out.print(" (¡Dcto. 10% aplicado!)");
        System.out.println();
    }
}

public class Restaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pedido> listaPedidos = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE PEDIDOS RESTAURANTE ---");
            System.out.println("1. Registrar nuevo pedido");
            System.out.println("2. Mostrar todos los pedidos");
            System.out.println("3. Calcular ingreso total del restaurante");
            System.out.println("4. Mostrar el pedido de mayor valor");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    // Punto a: Registrar pedidos
                    System.out.print("Nombre del cliente: "); String cli = sc.nextLine();
                    System.out.print("Plato solicitado: "); String pla = sc.nextLine();
                    System.out.print("Cantidad: "); int cant = sc.nextInt();
                    System.out.print("Precio Unitario: "); double precio = sc.nextDouble();
                    
                    listaPedidos.add(new Pedido(cli, pla, cant, precio));
                    System.out.println("¡Pedido registrado con exito!");
                    break;

                case 2:
                    System.out.println("\n--- LISTADO DE PEDIDOS ---");
                    if (listaPedidos.isEmpty()) System.out.println("No hay pedidos registrados.");
                    for (Pedido p : listaPedidos) p.mostrarPedido();
                    break;

                case 3:
                    // Punto d: Ingreso total
                    double ingresosTotales = 0;
                    for (Pedido p : listaPedidos) {
                        ingresosTotales += p.calcularTotalFinal();
                    }
                    System.out.printf("El ingreso total del restaurante es: $%.2f%n", ingresosTotales);
                    break;

                case 4:
                    // Punto e: Pedido de mayor valor
                    if (listaPedidos.isEmpty()) {
                        System.out.println("No hay pedidos para comparar.");
                    } else {
                        Pedido mayor = listaPedidos.get(0);
                        for (Pedido p : listaPedidos) {
                            if (p.calcularTotalFinal() > mayor.calcularTotalFinal()) {
                                mayor = p;
                            }
                        }
                        System.out.println("\n--- PEDIDO DE MAYOR VALOR ---");
                        mayor.mostrarPedido();
                    }
                    break;
            }
        } while (opcion != 5);
        
        System.out.println("Saliendo del sistema...");
        sc.close();
    }
}
