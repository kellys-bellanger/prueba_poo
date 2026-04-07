package Venta;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creamos un producto inicial para la tienda
        Producto prod = new Producto("A100", "Camiseta UAM", 350.0, 10);
        Venta gestor = new Venta();

        int opcion = 0;

        while (opcion != 3) {
            System.out.println("\n--- SISTEMA DE VENTAS TIENDA ---");
            System.out.println("1. Ver Inventario");
            System.out.println("2. Realizar Venta");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- PRODUCTO DISPONIBLE ---");
                    System.out.println("Nombre: " + prod.getNombre());
                    System.out.println("Precio: C$" + prod.getPrecio());
                    System.out.println("Stock: " + prod.getStock());
                    break;

                case 2:
                    System.out.print("¿Cuántas unidades desea vender?: ");
                    int cant = sc.nextInt();
                    double totalPagar = gestor.realizarVenta(prod, cant);

                    if (totalPagar > 0) {
                        System.out.println("TOTAL A COBRAR: C$" + totalPagar);
                    }
                    break;

                case 3:
                    System.out.println("Cerrando sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
