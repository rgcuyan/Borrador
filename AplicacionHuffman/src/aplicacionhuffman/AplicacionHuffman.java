package aplicacionhuffman;
import java.io.File;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */
public class AplicacionHuffman {

    private static final String EXTENSION = ".drrys";

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        leer.useLocale(Locale.ROOT);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Comprimir");
            System.out.println("2. Descomprimir");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");

            String opcion = leer.nextLine().trim();

            try {
                switch (opcion) {
                    case "1": {
                        System.out.print("Ruta del archivo .txt a comprimir: ");
                        String ruta = leer.nextLine().trim();
                        File archivoEntrada = new File(ruta);
                        if (!archivoEntrada.isFile()) {
                            System.out.println("Ruta invalida");
                            break;
                        }

                        long tamanoOriginal = archivoEntrada.length();

                        String nombreBase = quitarExtension(archivoEntrada.getName());
                        File archivoSalida = new File(archivoEntrada.getParentFile(), nombreBase + EXTENSION);

                        CompresionHuffman.comprimir(archivoEntrada, archivoSalida);

                        long tamanoComprimido = archivoSalida.length();

                        System.out.println("Archivo comprimido: " + archivoSalida.getAbsolutePath());
                        System.out.printf("Longitud original     : %,d bytes%n", tamanoOriginal);
                        System.out.printf("Longitud comprimido   : %,d bytes%n", tamanoComprimido);
                        break;
                    }
                    case "2": {
                        System.out.print("Ruta del archivo .drrys a descomprimir: ");
                        String ruta = leer.nextLine().trim();
                        File archivoEntrada = new File(ruta);
                        if (!archivoEntrada.isFile()) {
                            System.out.println("Ruta invalida");
                            break;
                        }
                        if (!archivoEntrada.getName().toLowerCase(Locale.ROOT).endsWith(EXTENSION)) {
                            System.out.println("El archivo debe tener extension " + EXTENSION);
                            break;
                        }

                        long tamanoComprimido = archivoEntrada.length();

                        String nombreBase = quitarExtension(archivoEntrada.getName());
                        File archivoSalida = new File(archivoEntrada.getParentFile(), nombreBase + ".txt");

                        DescompresionHuffman.descomprimir(archivoEntrada, archivoSalida);

                        long tamanoDescomprimido = archivoSalida.length();

                        System.out.println("Archivo descomprimido: " + archivoSalida.getAbsolutePath());
                        System.out.printf("Tamaño comprimido     : %,d bytes%n", tamanoComprimido);
                        System.out.printf("Tamaño descomprimido  : %,d bytes%n", tamanoDescomprimido);
                        break;
                    }
                    case "3":
                        System.out.println("Adios");
                        return;
                    default:
                        System.out.println("Opcion invalida");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String quitarExtension(String nombre) {
        int i = nombre.lastIndexOf('.');
        return (i <= 0) ? nombre : nombre.substring(0, i);
    }
}
