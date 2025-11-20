package parcial.pkg2;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Scanner;

public class Parcial2 {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        boolean repetir = true;

        while (repetir) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Comprimir (ingresar texto)");
            System.out.println("2. Descomprimir (desde archivo)");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            int opcion = leer.nextInt();
            leer.nextLine(); // limpiar '\n'

            switch (opcion) {
                case 1: { // COMPRIMIR
                    System.out.print("Ingrese texto: ");
                    String texto = leer.nextLine();

                    // Tamaño original en bytes UTF-8
                    int bytesOriginal = texto.getBytes(java.nio.charset.StandardCharsets.UTF_8).length;
                    System.out.println("Tamaño original (bytes UTF-8): " + bytesOriginal);

                    // --- RLE ---
                    String rleComp = algoritmoRLE.comprimir(texto);
                    System.out.println("Metodo RLE: " + rleComp);

                    // Guardar RLE
                    File outRLE = new File("RLEcompressor.txt");
                    try {
                        Files.writeString(outRLE.toPath(), rleComp, java.nio.charset.StandardCharsets.UTF_8);
                        System.out.println("RLE -> " + outRLE.getAbsolutePath());
                    } catch (IOException e) {
                        System.out.println("Error guardando RLE: " + e.getMessage());
                    }


                    CompresionHuffman.ResultadoHuffman hres = CompresionHuffman.comprimirTexto(texto);
                    System.out.println("Metodo Huffman: " + hres.bitString);

                    File outHFM = new File("HFMcompressor.txt");
                    try {
                        CompresionHuffman.guardarArchivoHuffman(outHFM, hres);
                        System.out.println("Huffman -> " + outHFM.getAbsolutePath());
                    } catch (IOException e) {
                        System.out.println("Error guardando Huffman: " + e.getMessage());
                    }

                    // Comparar tamaños
                    long tamRLE = outRLE.exists() ? outRLE.length() : Long.MAX_VALUE;
                    long tamHFM = outHFM.exists() ? outHFM.length() : Long.MAX_VALUE;

                    System.out.println("Tamaño RLE:     " + (tamRLE == Long.MAX_VALUE ? "N/A" : tamRLE + " bytes"));
                    System.out.println("Tamaño Huffman: " + (tamHFM == Long.MAX_VALUE ? "N/A" : tamHFM + " bytes"));
                    if (tamRLE != Long.MAX_VALUE && tamHFM != Long.MAX_VALUE) {
                        System.out.println("Mejor compresión: " + (tamRLE < tamHFM ? "RLE" : (tamHFM < tamRLE ? "Huffman" : "Empate")));
                    }

                    System.out.println("ARCHIVO GENERADO CON EXITO!");
                    break;
                }

                case 2: { // DESCOMPRIMIR
                    System.out.println("\n--- DESCOMPRESION ---");
                    System.out.println("1) Huffman");
                    System.out.println("2) RLE");
                    System.out.print("Opcion: ");
                    int sub = leer.nextInt();
                    leer.nextLine();

                    System.out.print("Ruta del archivo a descomprimir: ");
                    String rutaIn = leer.nextLine().trim();
                    File fin = new File(rutaIn);
                    if (!fin.isFile()) {
                        System.out.println("Ruta inválida.");
                        break;
                    }
                    File dir = fin.getParentFile() == null ? new File(".") : fin.getParentFile();

                    try {
                        if (sub == 1) {
                            File fout = new File(dir, "HFMdecompressed.txt");
                            String texto = CompresionHuffman.descomprimirArchivoHuffman(fin);
                            Files.writeString(fout.toPath(), texto, java.nio.charset.StandardCharsets.UTF_8);
                            System.out.println("Descompresión Huffman OK -> " + fout.getAbsolutePath());
                        } else if (sub == 2) {
                            File fout = new File(dir, "RLEdecompressed.txt");
                            String comp = Files.readString(fin.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                            String texto = algoritmoRLE.descomprimir(comp);
                            Files.writeString(fout.toPath(), texto, java.nio.charset.StandardCharsets.UTF_8);
                            System.out.println("Descompresión RLE OK -> " + fout.getAbsolutePath());
                        } else {
                            System.out.println("Opcion inválida.");
                        }
                    } catch (IOException e) {
                        System.out.println("Error en descomposición: " + e.getMessage());
                    }
                    break;
                }

                case 3:
                    repetir = false;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        leer.close();
    }
}
