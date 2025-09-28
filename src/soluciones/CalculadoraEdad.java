package soluciones;

// Archivo: SolucionCalculadoraEdad/src/CalculadoraEdad.java
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class CalculadoraEdad {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce tu fecha de nacimiento (formato dd/MM/yyyy):");
        String fechaTexto = lector.nextLine();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaNacimiento = LocalDate.parse(fechaTexto, formato);
        LocalDate fechaActual = LocalDate.now();

        int edad = Period.between(fechaNacimiento, fechaActual).getYears();

        System.out.println("Tienes " + edad + " años.");
    }
}