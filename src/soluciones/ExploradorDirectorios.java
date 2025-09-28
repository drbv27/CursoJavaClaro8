package soluciones;

// Archivo: SolucionExploradorDirectorios/src/ExploradorDirectorios.java
import java.io.File;
import java.util.Scanner;
public class ExploradorDirectorios {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce la ruta de un directorio a explorar:");
        String ruta = lector.nextLine();

        File directorio = new File(ruta);

        if (directorio.exists() && directorio.isDirectory()) {
            System.out.println("\n--- Contenido de: " + directorio.getAbsolutePath() + " ---");
            File[] contenido = directorio.listFiles();
            for (File elemento : contenido) {
                if (elemento.isDirectory()) {
                    System.out.println("[Directorio] " + elemento.getName());
                } else {
                    System.out.println("[Archivo]    " + elemento.getName());
                }
            }
        } else {
            System.out.println("Error: La ruta no existe o no es un directorio.");
        }
    }
}