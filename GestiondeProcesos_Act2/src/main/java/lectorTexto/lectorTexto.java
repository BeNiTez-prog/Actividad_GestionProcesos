package lectorTexto;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class lectorTexto {

    public static void main(String[] args) {
        // Define el nombre del archivo que se va a leer.
        File archivo = new File("C:\\Users\\gonbe\\IdeaProjects\\GestiondeProcesos_Act2\\fichero\\entrada.txt");

        // 1. Comprueba si el archivo existe en el directorio desde donde se ejecuta el programa.
        if (!archivo.exists()) {
            // Si no existe, muestra un mensaje de error más detallado y termina.
            System.err.println("Error: El archivo 'entrada.txt' no se ha encontrado.");
            System.err.println("El programa lo está buscando en: " + archivo.getAbsolutePath());
            System.exit(1); // Termina el programa con un código de error.
        }

        // 2. Si el archivo existe, procede a leerlo.
        // Se usa un bloque 'try-with-resources' para asegurar que el lector se cierre automáticamente.
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            // Lee el archivo línea por línea hasta que no queden más.
            while ((linea = br.readLine()) != null) {
                // Imprime cada línea en la salida estándar (la consola).
                System.out.println(linea);
            }
        } catch (IOException e) {
            // Si ocurre un error durante la lectura, lo notifica y termina.
            System.err.println("Error al leer el archivo: " + e.getMessage());
            System.exit(1);
        }
    }
}
