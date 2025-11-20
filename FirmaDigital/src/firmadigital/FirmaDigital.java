package firmadigital;
import java.io.*;
import java.security.MessageDigest;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class FirmaDigital {
     public static void main(String[] args) {
         System.out.println("Directorio actual: " + System.getProperty("user.dir"));
        Scanner leer = new Scanner(System.in);
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== SISTEMA DE FIRMA DIGITAL ===");
            System.out.println("1. Lectura del archivo \"porFirmar.txt\"");
            System.out.println("2. Lectura del archivo \"yaFirmado.txt\"");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            
            int opcion = leer.nextInt();
            leer.nextLine();
            
            switch (opcion) {
                case 1:
                    firmarArchivo();
                    break;
                case 2:
                    verificarArchivo();
                    break;
                case 3:
                    continuar = false;
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
        leer.close();
    }
    
    private static void firmarArchivo() {
        try {
            
            System.out.println("\n--- Leyendo porFirmar.txt ---");
            String contenido = leerArchivo("porFirmar.txt");
            System.out.println("Contenido:\n" + contenido);
            
          
            System.out.println("\n--- Generando firma SHA256 ---");
            String firma = generarSHA256(contenido);
            System.out.println("Firma: " + firma);
            
           
            System.out.println("\n--- Creando yaFirmado.txt ---");
            escribirArchivo("yaFirmado.txt", contenido + "\n" + firma);
            System.out.println("Archivo creado exitosamente");
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    
  
    private static void verificarArchivo() {
        try {
           
            System.out.println("\n--- Leyendo yaFirmado.txt ---");
            String contenidoCompleto = leerArchivo("yaFirmado.txt");
            System.out.println("Contenido:\n" + contenidoCompleto);
            
           
            String[] lineas = contenidoCompleto.split("\n");
            StringBuilder contenidoOriginal = new StringBuilder();
            for (int i = 0; i < lineas.length - 1; i++) {
                if (i > 0) contenidoOriginal.append("\n");
                contenidoOriginal.append(lineas[i]);
            }
            String firmaArchivo = lineas[lineas.length - 1];
            
            
            System.out.println("\n--- Generando firma SHA256 ---");
            String firmaGenerada = generarSHA256(contenidoOriginal.toString());
            System.out.println("Firma generada: " + firmaGenerada);
            System.out.println("Firma archivo:  " + firmaArchivo);
            
           
            System.out.println("\n--- Verificación ---");
            if (firmaArchivo.equals(firmaGenerada)) {
                System.out.println("VALIDO: La firma coincide");
            } else {
                System.out.println("INVALIDO: La firma no coincide");
            }
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    
    private static String leerArchivo(String nombre) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(nombre));
        StringBuilder sb = new StringBuilder();
        String linea;
        boolean primera = true;
        
        while ((linea = br.readLine()) != null) {
            if (!primera) sb.append("\n");
            sb.append(linea);
            primera = false;
        }
        br.close();
        return sb.toString();
    }
    
    private static void escribirArchivo(String nombre, String contenido) throws Exception {
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombre));
        bw.write(contenido);
        bw.close();
    }
    
    private static String generarSHA256(String texto) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(texto.getBytes("UTF-8"));
        StringBuilder hex = new StringBuilder();
        for (byte b : hash) {
            String h = Integer.toHexString(0xff & b);
            if (h.length() == 1) hex.append('0');
            hex.append(h);
        }
        return hex.toString();
    }
    
}
