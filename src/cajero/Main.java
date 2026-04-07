package cajero;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cliente cliente1 = new Cliente("Tu Nombre");
        Cuenta cuenta1 = new Cuenta("12345-ABC", 500.0, cliente1);

        int opcion;

        do {
            System.out.println("\n--- CAJERO AUTOMÁTICO ---");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    cuenta1.consultarSaldo();
                    break;
                case 2:
                    System.out.print("Monto a depositar: ");
                    double dep = sc.nextDouble();
                    cuenta1.depositar(dep);
                    break;
                case 3:
                    System.out.print("Monto a retirar: ");
                    double ret = sc.nextDouble();
                    cuenta1.retirar(ret);
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}


