package aplicacionhuffman;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
/**
 *
 * @author Gabriel
 */

class FlujoBitsEntrada implements AutoCloseable {
    private final DataInputStream entrada;
    private int byteActual = 0;
    private int bitsRestantes = 0;

    FlujoBitsEntrada(InputStream entrada) {
        this.entrada = (entrada instanceof DataInputStream) ? (DataInputStream) entrada : new DataInputStream(entrada);
    }

    // Devuelve 0/1 o -1 si EOF del stream de bytes
    int leerBit() throws IOException {
        if (bitsRestantes == 0) {
            int leido = entrada.read();
            if (leido == -1) return -1;
            byteActual = leido & 0xFF;
            bitsRestantes = 8;
        }
        int bit = (byteActual & 0x80) == 0 ? 0 : 1; // bit más significativo
        byteActual <<= 1;
        bitsRestantes--;
        return bit;
    }

    @Override
    public void close() throws IOException {
        entrada.close();
    }
}

