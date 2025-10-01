package filtraLineas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class filtraLineas {

    /**
     * El punto de entrada principal de la aplicación.
     * Lee líneas de la entrada estándar y muestra solo aquellas que tienen más de 20 caracteres.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan en esta aplicación).
     */
    public static void main(String[] args) {
        // Usamos un bloque try-with-resources para asegurar que el BufferedReader se cierre automáticamente.
        // InputStreamReader convierte el flujo de bytes de System.in a un flujo de caracteres.
        // BufferedReader lee texto de un flujo de caracteres, almacenando caracteres en búfer para una lectura eficiente.
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String linea;

            // Leemos líneas de la entrada estándar hasta que no queden más (el usuario presiona Ctrl+D en Linux/macOS o Ctrl+Z en Windows).
            while ((linea = reader.readLine()) != null) {
                // Comprobamos si la longitud de la línea es mayor que 20.
                if (linea.length() > 20) {
                    // Si cumple la condición, la imprimimos en la salida estándar.
                    System.out.println(linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer de la entrada estándar: " + e.getMessage());
        }
    }
}
