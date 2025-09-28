package ejerciciosClase;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class DemoFechas {
    public static void main(String[] args) {
        // --- Creación y Manipulación ---
        LocalDate fechaDeHoy = LocalDate.now();
        LocalDateTime ahora = LocalDateTime.now();
        System.out.println("La fecha de hoy es: " + fechaDeHoy);
        System.out.println("Fecha y hora actuales: " + ahora);

        LocalDate fechaDeContratacion = LocalDate.of(2022, Month.JANUARY, 15);
        System.out.println("Fecha de contratación: " + fechaDeContratacion);

        LocalDate fechaFutura = fechaDeHoy.plusDays(10);
        System.out.println("Hoy más 10 días será: " + fechaFutura);

        // --- Formateo de Fechas ---
        System.out.println("\n--- Formateo de Fechas ---");
        DateTimeFormatter formatoLatino = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaFormateada = fechaDeContratacion.format(formatoLatino);
        System.out.println("Fecha de contratación (formato latino): " + fechaFormateada);

        // --- Parseo de Fechas ---
        String fechaTexto = "25/12/2025";
        LocalDate navidad = LocalDate.parse(fechaTexto, formatoLatino);
        System.out.println("El texto '" + fechaTexto + "' se convierte en la fecha: " + navidad);
    }
}