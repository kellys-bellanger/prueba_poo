package Venta;

public class Venta {
    public double realizarVenta(Producto p, int cantidad) {

        // Validación
        if (cantidad > 0 && cantidad <= p.getStock()) {
                p.reducirStock(cantidad); // Llamamos al método de la clase Producto
                double total = p.getPrecio() * cantidad;
                System.out.println("Venta exitosa: " + p.getNombre());
                return total;
        } else {
                System.out.println("Error: Stock insuficiente o cantidad inválida.");
                return 0; // Si no se vende, el total es 0
        }
    }
}

