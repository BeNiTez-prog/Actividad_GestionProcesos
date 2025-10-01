package contadorPalabras;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Esta clase cuenta el número total de palabras recibidas desde la entrada estándar.
 * Una palabra se define como cualquier secuencia de caracteres separada por uno o más espacios en blanco.
 */
public class contadorPalabras {

    /**
     * El método principal que se ejecuta al iniciar el programa.
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        // Usamos try-with-resources para gestionar automáticamente los flujos de entrada y salida.
        // BufferedReader para leer la entrada y BufferedWriter para escribir la salida.
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out))) {

            String linea;
            int totalPalabras = 0;

            // Leemos línea por línea hasta que no haya más entrada (EOF).
            while ((linea = reader.readLine()) != null) {
                // Eliminamos espacios en blanco al inicio y al final de la línea.
                String lineaLimpia = linea.trim();
                // Si la línea no está vacía después de limpiarla...
                if (!lineaLimpia.isEmpty()) {
                    // ...dividimos la línea por uno o más espacios en blanco ("\\s+").
                    String[] palabras = lineaLimpia.split("\\s+");
                    totalPalabras += palabras.length; // Sumamos el número de palabras encontradas.
                }
            }
            // Escribimos el resultado en el flujo de salida usando el BufferedWriter.
            // Convertimos el entero a String para poder escribirlo.
            writer.write(String.valueOf(totalPalabras));
            writer.newLine(); // Añadimos un salto de línea, equivalente a println.
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
