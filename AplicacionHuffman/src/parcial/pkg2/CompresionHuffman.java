package parcial.pkg2;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;

public class CompresionHuffman {

    public static class ResultadoHuffman {
        public final int[] freq;        
        public final String bitString;  
        public ResultadoHuffman(int[] f, String bits) { this.freq = f; this.bitString = bits; }
    }

    private static class Nodo {
        byte val; long freq; Nodo izq, der;
        Nodo(byte v, long f, Nodo l, Nodo r) { val = v; freq = f; izq = l; der = r; }
        boolean hoja() { return izq == null && der == null; }
    }

    // ---------- COMPRESION DESDE TEXTO ----------
    public static ResultadoHuffman comprimirTexto(String texto) {
        byte[] data = texto.getBytes(StandardCharsets.UTF_8);
        int[] freq = new int[256];
        for (byte b : data) freq[b & 0xFF]++;

        // árbol
        Nodo raiz = construirArbol(freq);
        Map<Byte,String> tabla = new HashMap<>();
        construirCodigos(raiz, "", tabla);

        
        StringBuilder bits = new StringBuilder();
        for (byte b : data) bits.append(tabla.get(b));
        return new ResultadoHuffman(freq, bits.toString());
    }

    
    public static void guardarArchivoHuffman(File out, ResultadoHuffman res) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(out.toPath(), StandardCharsets.UTF_8)) {
            bw.write("HFH1"); bw.newLine();
            // 256 ints separados por espacios
            for (int i = 0; i < 256; i++) {
                if (i > 0) bw.write(" ");
                bw.write(Integer.toString(res.freq[i]));
            }
            bw.newLine();
            bw.write(res.bitString);
            bw.newLine();
        }
    }

    // ---------- DESCOMPRESION DESDE ARCHIVO ----------
    public static String descomprimirArchivoHuffman(File in) throws IOException {
        List<String> lineas = Files.readAllLines(in.toPath(), StandardCharsets.UTF_8);
        if (lineas.size() < 3 || !lineas.get(0).trim().equals("HFH1"))
            throw new IOException("Formato Huffman inválido");

        String[] parts = lineas.get(1).trim().split("\\s+");
        if (parts.length != 256) throw new IOException("Tabla de frecuencias inválida");

        int[] freq = new int[256];
        long total = 0;
        for (int i = 0; i < 256; i++) { 
            freq[i] = Integer.parseInt(parts[i]); 
            total += freq[i];
        }
        String bits = lineas.get(2).trim();

        if (total == 0) return ""; // vacío

        Nodo raiz = construirArbol(freq);

        // caso símbolo único
        if (raiz.hoja()) {
            char unico = new String(new byte[]{raiz.val}, StandardCharsets.UTF_8).charAt(0);
            // reconstruir 'total' bytes del mismo valor
            byte b = raiz.val;
            byte[] arr = new byte[(int) total];
            Arrays.fill(arr, b);
            return new String(arr, StandardCharsets.UTF_8);
        }

        // decode
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Nodo cur = raiz;
        long escritos = 0;
        for (int i = 0; i < bits.length() && escritos < total; i++) {
            char bit = bits.charAt(i);
            cur = (bit == '0') ? cur.izq : cur.der;
            if (cur.hoja()) {
                out.write(cur.val & 0xFF);
                escritos++;
                cur = raiz;
            }
        }
        if (escritos != total) throw new IOException("Bits insuficientes o corruptos");
        return out.toString(StandardCharsets.UTF_8);
    }

    // ---------- Núcleo ----------
    private static Nodo construirArbol(int[] freq) {
        PriorityQueue<Nodo> pq = new PriorityQueue<>(Comparator.comparingLong(n -> n.freq));
        for (int i = 0; i < 256; i++) if (freq[i] > 0) pq.add(new Nodo((byte) i, freq[i], null, null));
        if (pq.isEmpty()) return new Nodo((byte)0, 0, null, null);
        if (pq.size() == 1) { // un solo símbolo
            Nodo u = pq.poll();
            return new Nodo((byte)0, u.freq, u, null);
        }
        while (pq.size() > 1) {
            Nodo a = pq.poll(), b = pq.poll();
            pq.add(new Nodo((byte)0, a.freq + b.freq, a, b));
        }
        return pq.poll();
    }

    private static void construirCodigos(Nodo n, String pref, Map<Byte,String> tabla) {
        if (n.hoja()) { tabla.put(n.val, pref.isEmpty() ? "0" : pref); return; }
        construirCodigos(n.izq, pref + "0", tabla);
        if (n.der != null) construirCodigos(n.der, pref + "1", tabla);
    }
}
