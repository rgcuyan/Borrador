package firmadigital;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 *
 * @author Gabriel
 */
public class GestorArchivos {
    public String leerArchivo(String nombreArchivo) throws Exception {
        File archivo = new File(nombreArchivo);
        
        if (!archivo.exists()) {
            throw new FileNotFoundException("El archivo \"" + nombreArchivo + "\" no existe en el directorio actual.");
        }
        
        if (!archivo.canRead()) {
            throw new IOException("No se tienen permisos para leer el archivo \"" + nombreArchivo + "\".");
        }
        
        try {
            byte[] contenidoBytes = Files.readAllBytes(Paths.get(nombreArchivo));
            String contenido = new String(contenidoBytes, StandardCharsets.UTF_8);
            
            if (contenido.endsWith("\n") || contenido.endsWith("\r\n")) {
                contenido = contenido.substring(0, contenido.lastIndexOf("\n"));
            }
            
            return contenido;
            
        } catch (IOException e) {
            throw new Exception("Error al leer el archivo \"" + nombreArchivo + "\": " + e.getMessage());
        }
    }
    
    public void escribirArchivo(String nombreArchivo, String contenido) throws Exception {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(nombreArchivo), 
                        StandardCharsets.UTF_8))) {
            
            writer.write(contenido);
            
        } catch (IOException e) {
            throw new Exception("Error al escribir el archivo \"" + nombreArchivo + "\": " + e.getMessage());
        }
    }
    
    public boolean existeArchivo(String nombreArchivo) {
        return new File(nombreArchivo).exists();
    }
}
