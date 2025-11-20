package firmadigital;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/**
 *
 * @author Gabriel
 */
public class GeneradorFirma {
    public String generarFirmaSHA256(String texto) throws Exception {
        try {  
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            byte[] hashBytes = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            
            return bytesToHex(hashBytes);
            
        } catch (NoSuchAlgorithmException e) {
            throw new Exception("Error: Algoritmo SHA-256 no disponible en este sistema.");
        }
    }
    
    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        
        return hexString.toString();
    }
    
    public boolean esFirmaValida(String firma) {
        return firma != null && firma.matches("[0-9a-f]{64}");
    }
}
