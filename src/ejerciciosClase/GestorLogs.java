package ejerciciosClase;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

public class GestorLogs {
    public static void main(String[] args) {
        // 1. Apuntar al directorio de logs
        File dirLogs = new File("logs");
        if (!dirLogs.exists()) {
            System.out.println("Creando directorio 'logs'...");
            dirLogs.mkdir();
        }

        // 2. Crear un nombre de archivo dinámico con la fecha de hoy
        String nombreArchivo = "log-" + LocalDate.now().toString() + ".txt";
        File archivoLog = new File(dirLogs, nombreArchivo);

        // 3. Intentar crear el archivo
        try {
            if (archivoLog.createNewFile()) {
                System.out.println("Archivo de log creado: " + archivoLog.getName());
            } else {
                System.out.println("El archivo de log para hoy ya existía.");
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al crear el archivo: " + e.getMessage());
        }

        // 4. (Opcional) Eliminar el archivo para poder correr el script de nuevo
        System.out.println("Intentando eliminar el archivo para la próxima ejecución...");
        if (archivoLog.delete()) {
            System.out.println("¡Archivo eliminado con éxito!");
        }
    }
}