import java.io.*;

public class LimpiarArchivo {

    public static void main(String[] args) {

        // TODO 1: Validar los argumentos (debe haber 2: entrada y salida)
        if (args.length != 2) {
            System.out.println("Uso: java LimpiarArchivo <entrada.txt> <salida.txt>");
            return; // Terminar el programa si faltan argumentos
        }

        // TODO 2: Obtener las rutas de entrada y salida desde args
        String archivoEntrada = args[0];
        String archivoSalida = args[1];

        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            // TODO 3: Abrir los flujos
            br = new BufferedReader(new FileReader(archivoEntrada));
            bw = new BufferedWriter(new FileWriter(archivoSalida));

            String linea;
            int contador = 0; // Contador de líneas válidas

            // TODO 4: Leer línea a línea
            while ((linea = br.readLine()) != null) {

                // TODO 5: Procesamiento por línea
                linea = linea.trim(); // Quitar espacios al inicio y final

                // Saltar líneas vacías o comentarios (#)
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }

                contador++;
                // Escribir línea con formato "n\tcontenido"
                bw.write(contador + "\t" + linea);
                bw.newLine();
            }

            // TODO 6: Asegurar que todo se escribe
            bw.flush();

            // TODO 9 (opcional): Imprimir resumen
            System.out.println("Archivo procesado correctamente.");
            System.out.println("Total de líneas escritas: " + contador);
            System.out.println("Archivo de salida: " + archivoSalida);

        } catch (IOException e) {
            // TODO 7: Manejar errores de E/S
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } finally {
            // TODO 8: Cerrar manualmente los recursos
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el BufferedWriter.");
                }
            }
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el BufferedReader.");
                }
            }
        }
    }
}
