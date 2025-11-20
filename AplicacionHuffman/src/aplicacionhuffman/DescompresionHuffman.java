package aplicacionhuffman;
import java.io.*;
import java.util.Arrays;

/**
 *
 * @author Gabriel
 */
public class DescompresionHuffman {

    private static final byte[] CABECERA = "DRRYS1".getBytes();

    public static void descomprimir(File archivoEntrada, File archivoSalida) throws IOException {
        try (DataInputStream datosIn = new DataInputStream(new BufferedInputStream(new FileInputStream(archivoEntrada)))) {
            // 1) Cabecera
            byte[] cabeceraLeida = new byte[CABECERA.length];
            datosIn.readFully(cabeceraLeida);
            if (!Arrays.equals(cabeceraLeida, CABECERA)) {
                throw new IOException("Cabecera inválida: no es un .drrys válido.");
            }

            int[] frecuencias = new int[256];
            long simbolosTotales = 0L;
            for (int i = 0; i < 256; i++) {
                frecuencias[i] = datosIn.readInt();
                simbolosTotales += frecuencias[i];
            }
            long totalBits = datosIn.readLong();

            if (totalBits == 0L) { // archivo vacío
                try (OutputStream salida = new BufferedOutputStream(new FileOutputStream(archivoSalida))) {
                }
                return;
            }

            // 2) Reconstruir árbol
            NodoHuffman arbol = construirArbol(frecuencias);

            // 3) Leer bits y reconstruir bytes
            try (FlujoBitsEntrada bitsEntrada = new FlujoBitsEntrada(datosIn); OutputStream salida = new BufferedOutputStream(new FileOutputStream(archivoSalida))) {

                NodoHuffman nodo = arbol;
                long bitsLeidos = 0L;
                long simbolosEscritos = 0L;

                while (bitsLeidos < totalBits) {
                    int bit = bitsEntrada.leerBit();
                    if (bit == -1) {
                        break;
                    }
                    bitsLeidos++;

                    nodo = (bit == 0) ? nodo.izquierdo : nodo.derecho;

                    if (nodo.esHoja()) {
                        salida.write(nodo.valor);
                        simbolosEscritos++;
                        nodo = arbol;
                    }
                }
                salida.flush();
                if (simbolosEscritos != simbolosTotales) {
                    System.err.printf("Aviso: símbolos esperados: %d, escritos: %d%n", simbolosTotales, simbolosEscritos);
                }
            }
        }
    }

    private static NodoHuffman construirArbol(int[] frecuencias) {
        java.util.PriorityQueue<NodoHuffman> cola = new java.util.PriorityQueue<>(java.util.Comparator.comparingLong(n -> n.frecuencia));
        for (int i = 0; i < 256; i++) {
            if (frecuencias[i] > 0) {
                cola.add(new NodoHuffman((byte) i, frecuencias[i], null, null));
            }
        }
        if (cola.size() == 1) {
            NodoHuffman unico = cola.poll();
            return new NodoHuffman((byte) 0, unico.frecuencia, unico, null);
        }
        while (cola.size() > 1) {
            NodoHuffman a = cola.poll(), b = cola.poll();
            cola.add(new NodoHuffman((byte) 0, a.frecuencia + b.frecuencia, a, b));
        }
        return cola.poll();
    }
}
