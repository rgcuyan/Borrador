package aplicacionhuffman;
import java.io.IOException;
import java.io.OutputStream;
/**
 *
 * @author Gabriel
 */

class FlujoBitsSalida implements AutoCloseable {
    private final OutputStream salida;
    private int byteEnConstruccion = 0;
    private int bitsAcumulados = 0;

    FlujoBitsSalida(OutputStream salida) {
        this.salida = salida;
    }

    // Escribe un bit (0 o 1)
    void escribirBit(int bit) throws IOException {
        byteEnConstruccion = (byteEnConstruccion << 1) | (bit & 1);
        bitsAcumulados++;
        if (bitsAcumulados == 8) volcarByte();
    }

    // Convierte "0101..." en bits reales
    void escribirBits(String bits) throws IOException {
        for (int i = 0; i < bits.length(); i++) {
            char c = bits.charAt(i);
            escribirBit(c == '1' ? 1 : 0);
        }
    }

    private void volcarByte() throws IOException {
        salida.write(byteEnConstruccion);
        byteEnConstruccion = 0;
        bitsAcumulados = 0;
    }

    void vaciar() throws IOException {
        if (bitsAcumulados > 0) {
            byteEnConstruccion <<= (8 - bitsAcumulados); // padding con 0s
            volcarByte();
        }
        salida.flush();
    }

    @Override
    public void close() throws IOException {
        vaciar();
        salida.close();
    }
}

