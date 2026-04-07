package cajero;

public class Cuenta {
    private String numeroCuenta;
    private double saldo;
    private Cliente titular;

    public Cuenta(String numeroCuenta, double saldo, Cliente titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        // Validación corregida para ser más clara
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso de: $" + monto + ". Saldo restante: $" + saldo);
        } else if (monto > saldo) {
            System.out.println("Error: Fondos insuficientes. Tu saldo es: $" + saldo);
        } else {
            System.out.println("Error: Monto inválido.");
        }
    }

    public void consultarSaldo() {
        System.out.println("--- ESTADO DE CUENTA ---");
        // Asegúrate que la clase Cliente tenga getNombre()
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("No. Cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println("------------------------");
    }

    // Es buena práctica agregar un getter para el saldo
    public double getSaldo() {
        return saldo;
    }
}