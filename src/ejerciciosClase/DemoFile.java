package ejerciciosClase;

import java.io.File;
import java.io.IOException;

public class DemoFile {
    public static void main(String[] args) {
        // 1. Creamos un objeto File que representa un directorio.
        File miDirectorio = new File("mi_carpeta_de_prueba");

        System.out.println("La ruta apunta a: " + miDirectorio.getAbsolutePath());
        System.out.println("¿Existe? " + miDirectorio.exists());

        if (!miDirectorio.exists()) {
            System.out.println("El directorio no existe. Creándolo...");
            if (miDirectorio.mkdir()) { // mkdir() crea el directorio
                System.out.println("¡Directorio creado con éxito!");
            }
        }

        // 2. Creamos un objeto File para un archivo DENTRO de ese directorio
        File miArchivo = new File(miDirectorio, "reporte.txt");
        System.out.println("\n¿Existe el archivo '" + miArchivo.getName() + "'? " + miArchivo.exists());

        if (!miArchivo.exists()) {
            System.out.println("El archivo no existe. Creándolo...");
            try {
                if (miArchivo.createNewFile()) {
                    System.out.println("¡Archivo creado con éxito!");
                }
            } catch (IOException e) {
                System.out.println("Error al crear el archivo: " + e.getMessage());
            }
        }
    }
}