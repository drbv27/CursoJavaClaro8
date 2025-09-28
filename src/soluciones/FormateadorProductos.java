package soluciones;

// Archivo: SolucionFormateadorProductos/src/FormateadorProductos.java
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;
public class FormateadorProductos {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.print("Nombre del producto: ");
        String nombre = lector.nextLine();
        System.out.print("Cantidad en inventario: ");
        int cantidad = lector.nextInt();
        System.out.print("Precio unitario: ");
        double precio = lector.nextDouble();

        DecimalFormat formatoCantidad = new DecimalFormat("#,###");
        NumberFormat formatoPrecio = NumberFormat.getCurrencyInstance(new Locale("es", "CR"));

        System.out.println("\n--- Resumen del Producto ---");
        System.out.println("Producto: " + nombre);
        System.out.println("Inventario: " + formatoCantidad.format(cantidad) + " unidades");
        System.out.println("Precio: " + formatoPrecio.format(precio));
    }
}