package pro.bakoai.apipvittransaction.core.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
@Slf4j
public class PVitEncrypterService {
    
    @Value("${application.encryption-key}")
    private String encryptionKey;
    
    @Value("${application.encryption-cipher:AES}")
    private String encryptionCipher;
    
    @Value("${application.previous-encryption-key:}")
    private String previousEncryptionKey;
    
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";
    
    /**
     * Décrypte une chaîne de caractères
     * 
     * @param encryptedValue la valeur chiffrée à décrypter
     * @return la valeur déchiffrée
     * @throws RuntimeException si le déchiffrement échoue
     */
    public String decryptString(String encryptedValue) {
        log.info("key: {}", encryptionKey);
        log.info("cipher: {}", encryptionCipher);
        log.info("encryptedValue: {}", encryptedValue);

        try {
            return decrypt(encryptedValue, parseKey(encryptionKey));
        } catch (Exception e) {
            // Essayer avec l'ancienne clé si disponible
            if (previousEncryptionKey != null && !previousEncryptionKey.isEmpty()) {
                try {
                    return decrypt(encryptedValue, parseKey(previousEncryptionKey));
                } catch (Exception ex) {
                    throw new RuntimeException("Échec du déchiffrement avec les deux clés", ex);
                }
            }
            throw new RuntimeException("Échec du déchiffrement", e);
        }
    }
    
    /**
     * Chiffre une chaîne de caractères
     * 
     * @param plainValue la valeur à chiffrer
     * @return la valeur chiffrée
     */
    public String encryptString(String plainValue) {
        try {
            return encrypt(plainValue, parseKey(encryptionKey));
        } catch (Exception e) {
            throw new RuntimeException("Échec du chiffrement", e);
        }
    }
    
    /**
     * Parse la clé de chiffrement depuis base64
     * 
     * @param key la clé en base64
     * @return la clé décodée
     */
    private byte[] parseKey(String key) {
        if (key == null || key.isEmpty()) {
            throw new RuntimeException("Clé de chiffrement PVit manquante");
        }
        return Base64.getDecoder().decode(key);
    }
    
    /**
     * Effectue le déchiffrement
     */
    private String decrypt(String encryptedValue, byte[] key) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(key, ALGORITHM);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedValue);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes);
    }
    
    /**
     * Effectue le chiffrement
     */
    private String encrypt(String plainValue, byte[] key) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(key, ALGORITHM);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        
        byte[] encryptedBytes = cipher.doFinal(plainValue.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
}
