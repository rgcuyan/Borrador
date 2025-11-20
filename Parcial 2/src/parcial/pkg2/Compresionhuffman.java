package parcial.pkg2;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 *
 * @author Gabriel
 */
public class Compresionhuffman {
     // ===================== API =====================
    public static void comprimirArchivo(String rutaEntrada, String rutaSalida) {
        try {
            byte[] data = Files.readAllBytes(Paths.get(rutaEntrada));
            if (data.length == 0) {
                // Archivo vacío: header de ceros y nada de payload
                try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(rutaSalida)))) {
                    for (int i = 0; i < 256; i++) out.writeInt(0);
                }
                return;
            }

            int[] freq = contarFrecuencias(data);
            Nodo raiz = construirArbol(freq);
            Map<Byte, String> tabla = construirTabla(raiz);

            try (DataOutputStream headerOut = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(rutaSalida)))) {
                // Header: 256 ints (frecuencias)
                for (int i = 0; i < 256; i++) headerOut.writeInt(freq[i]);
                headerOut.flush();

                // Payload: bits Huffman
                try (BitOutputStream bitOut = new BitOutputStream(new BufferedOutputStream(new FileOutputStream(rutaSalida, true)))) {
                    for (byte b : data) {
                        String code = tabla.get(b);
                        for (int i = 0; i < code.length(); i++) bitOut.writeBit(code.charAt(i) == '1' ? 1 : 0);
                    }
                    bitOut.flush();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al comprimir: " + e.getMessage(), e);
        }
    }

    public static void descomprimirArchivo(String rutaEntrada, String rutaSalida) {
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(rutaEntrada)))) {
            int[] freq = new int[256];
            long total = 0;
            for (int i = 0; i < 256; i++) {
                freq[i] = in.readInt();
                total += freq[i];
            }
            if (total == 0) {
                Files.write(Paths.get(rutaSalida), new byte[0]);
                return;
            }

            Nodo raiz = construirArbol(freq);
            try (BitInputStream bitIn = new BitInputStream(new BufferedInputStream(new FileInputStream(rutaEntrada)))) {
                // Saltar header (256 * 4 bytes)
                long toSkip = 256L * 4;
                while (toSkip > 0) toSkip -= bitIn.skip(toSkip);

                try (OutputStream out = new BufferedOutputStream(new FileOutputStream(rutaSalida))) {
                    Nodo actual = raiz;
                    long escritos = 0;

                    // Edge case: solo un símbolo (árbol con raíz hoja)
                    boolean singleSymbol = raiz.isLeaf();

                    if (singleSymbol) {
                        // No hay bits en payload; escribir 'total' veces el único byte
                        byte unico = raiz.value;
                        for (long i = 0; i < total; i++) out.write(unico);
                    } else {
                        while (escritos < total) {
                            int bit = bitIn.readBit();
                            if (bit == -1) throw new EOFException("Trama Huffman incompleta.");
                            actual = (bit == 0) ? actual.Izquierda : actual.Derecha;
                            if (actual.isLeaf()) {
                                out.write(actual.value & 0xFF);
                                escritos++;
                                actual = raiz;
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al descomprimir: " + e.getMessage(), e);
        }
    }

    // ===================== Núcleo Huffman =====================
    private static int[] contarFrecuencias(byte[] data) {
        int[] f = new int[256];
        for (byte b : data) f[b & 0xFF]++;
        return f;
    }

    private static Nodo construirArbol(int[] freq) {
        PriorityQueue<Nodo> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.freq));
        for (int i = 0; i < 256; i++) if (freq[i] > 0) pq.add(new Nodo((byte) i, freq[i], null, null));
        if (pq.isEmpty()) return new Nodo((byte) 0, 0, null, null);          // vacío
        if (pq.size() == 1) { // edge-case: solo 1 símbolo -> crear nodo dummy para dar profundidad
            Nodo unico = pq.poll();
            Nodo dummy = new Nodo((byte) 0, 0, null, null);
            return new Nodo((byte) 0, unico.freq, unico, dummy);
        }
        while (pq.size() > 1) {
            Nodo a = pq.poll();
            Node b = pq.poll();
            pq.add(new Nodo((byte) 0, a.freq + b.freq, a, b));
        }
        return pq.poll();
    }

    private static Map<Byte, String> construirTabla(Nodo raiz) {
        Map<Byte, String> tabla = new HashMap<>();
        construirCodigos(raiz, "", tabla);
        return tabla;
    }

    private static void construirCodigos(Nodo n, String pref, Map<Byte, String> tabla) {
        if (n.isLeaf()) {
            tabla.put(n.value, pref.isEmpty() ? "0" : pref); // si única hoja, código "0"
            return;
        }
        construirCodigos(n.Izquierda, pref + "0", tabla);
        construirCodigos(n.Derecha, pref + "1", tabla);
    }

    private static class Nodo {
        byte value;
        int freq;
        Nodo Izquierda;
        Nodo Derecha;
        Nodo(byte v, int f, Nodo l, Nodo r) { value = v; freq = f; Izquierda = l; Derecha = r; }
        boolean isLeaf() { return Izquierda == null && Derecha == null; }
    }

    private static class BitOutputStream implements Closeable, Flushable {
        private final OutputStream out;
        private int buffer = 0, nbits = 0;
        BitOutputStream(OutputStream out) { this.out = out; }
        void writeBit(int bit) throws IOException {
            buffer = (buffer << 1) | (bit & 1);
            nbits++;
            if (nbits == 8) flushByte();
        }
        private void flushByte() throws IOException {
            out.write(buffer);
            buffer = 0; nbits = 0;
        }
        @Override
        public void flush() throws IOException {
            if (nbits > 0) {
                buffer <<= (8 - nbits);
                flushByte();
            }
            out.flush();
        }
        @Override
        public void close() throws IOException { try (out) {
            flush();
            }
}
    }

    private static class BitInputStream implements Closeable {
        private final InputStream in;
        private int buffer = 0, nbits = 0;
        BitInputStream(InputStream in) { this.in = in; }
        int readBit() throws IOException {
            if (nbits == 0) {
                int b = in.read();
                if (b == -1) return -1;
                buffer = b; nbits = 8;
            }
            int bit = (buffer >> 7) & 1;
            buffer <<= 1;
            nbits--;
            return bit;
        }
        long skip(long n) throws IOException { return in.skip(n); }
        @Override
        public void close() throws IOException { in.close(); }
    }
}
