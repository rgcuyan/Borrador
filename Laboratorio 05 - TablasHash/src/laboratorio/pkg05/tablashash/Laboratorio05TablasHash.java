package laboratorio.pkg05.tablashash;
import java.util.Scanner;

public class Laboratorio05TablasHash {
    //Main
    public static void main(String[] args) {
        HashTable tabla = new HashTable(16);
        Scanner leer = new Scanner(System.in);

        //Codigo para ingreso de informacion
        System.out.println("Ingrese nombres (ENTER para terminar):");
        while (true) {
            System.out.print("> ");
            String linea = leer.nextLine();
            if (linea == null || linea.trim().isEmpty()) {
                break;
            }
            tabla.put(linea);
        }
        leer.close();

        System.out.println("\nResultados:");
        tabla.print();
    }

    // ===== Tabla Hash sencilla (encadenamiento) =====
    static class HashTable {

        static class Node {

            String key;
            int count;
            Node next;

            Node(String k) {
                key = k;
                count = 1;
            }
        }

        private final Node[] buckets;
        private final int capacity;

        public HashTable(int capacity) {
            this.capacity = capacity;
            this.buckets = new Node[capacity];
        }

        // Hash simple que usa todos los caracteres (base 31)
        private int hash(String s) {
            int h = 0;
            for (int i = 0; i < s.length(); i++) {
                h = h * 31 + s.charAt(i);
            }
            if (h < 0) {
                h = -h;
            }
            return h % capacity;
        }

        // Normaliza de forma básica
        private String normalize(String s) {
            if (s == null) {
                return "";
            }
            s = s.trim().toLowerCase();
            s = s.replaceAll("\\s+", " ");
            return s;
        }

        public void put(String name) {
            String key = normalize(name);
            if (key.isEmpty()) {
                return;
            }

            int idx = hash(key);
            Node cur = buckets[idx];

            while (cur != null) {
                if (cur.key.equals(key)) {
                    cur.count++;
                    return;
                }
                cur = cur.next;
            }

            Node n = new Node(key);
            n.next = buckets[idx];
            buckets[idx] = n;
        }

        public int getCount(String name) {
            String key = normalize(name);
            if (key.isEmpty()) {
                return 0;
            }

            int idx = hash(key);
            Node cur = buckets[idx];
            while (cur != null) {
                if (cur.key.equals(key)) {
                    return cur.count;
                }
                cur = cur.next;
            }
            return 0;
        }

        public void print() {
            for (int i = 0; i < capacity; i++) {
                Node cur = buckets[i];
                if (cur != null) {
                    System.out.print("[" + i + "]: ");
                    while (cur != null) {
                        System.out.print(cur.key + "(" + cur.count + ") ");
                        cur = cur.next;
                    }
                    System.out.println();
                }
            }
        }
    }
}
