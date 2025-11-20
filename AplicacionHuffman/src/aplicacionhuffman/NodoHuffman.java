package aplicacionhuffman;

/**
 *
 * @author Gabriel
 */
class NodoHuffman implements Comparable<NodoHuffman> {
    final byte valor;            // válido en hojas
    final long frecuencia;
    final NodoHuffman izquierdo, derecho;

    NodoHuffman(byte valor, long frecuencia, NodoHuffman izquierdo, NodoHuffman derecho) {
        this.valor = valor;
        this.frecuencia = frecuencia;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }

    boolean esHoja() { return izquierdo == null && derecho == null; }

    @Override
    public int compareTo(NodoHuffman o) {
        return Long.compare(this.frecuencia, o.frecuencia);
    }
}
