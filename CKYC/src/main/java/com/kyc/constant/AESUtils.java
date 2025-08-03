package com.kyc.constant;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;

@Service
public class AESUtils {

    // Secret key for the AES algorithm
    private static final String SECRET = "René Über";

    // Encrypt method using AES in CBC mode with PKCS5Padding
    public static String encrypt(String plainText) {
        byte[] encryptedData = null;
        try {
            // Use an 8-byte salt (can be random in real-world applications)
            byte[] saltData = new byte[8];
            Arrays.fill(saltData, (byte) 0);  // For this example, we'll use an empty salt

            // MD5 hashing for key and IV generation
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[][] keyAndIV = GenerateKeyAndIV(32, 16, 1, saltData, SECRET.getBytes(StandardCharsets.UTF_8), md5);

            SecretKeySpec key = new SecretKeySpec(keyAndIV[0], "AES");
            IvParameterSpec iv = new IvParameterSpec(keyAndIV[1]);

            // Initialize the Cipher object for AES/CBC/PKCS5Padding encryption
            Cipher aesCBC = Cipher.getInstance("AES/CBC/PKCS5Padding");
            aesCBC.init(Cipher.ENCRYPT_MODE, key, iv);

            // Perform encryption
            encryptedData = aesCBC.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

            // Encode the result into Base64 to make it a string
            byte[] resultData = new byte[8 + encryptedData.length];
            System.arraycopy(saltData, 0, resultData, 0, 8); // Copy salt at the beginning
            System.arraycopy(encryptedData, 0, resultData, 8, encryptedData.length); // Copy encrypted data after salt

            // Return the Base64 encoded ciphertext
            return Base64.getEncoder().encodeToString(resultData);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Decrypt method to decrypt the Base64 encoded ciphertext
    public static String decrypt(String cipherText) {
        String decryptedText = null;
        try {
            // Ensure proper Base64 padding
            cipherText = cipherText.replaceAll(" ", "+"); // Handle spaces in Base64
            int mod4 = cipherText.length() % 4;
            if (mod4 > 0) {
                cipherText += "=".repeat(4 - mod4); // Add correct padding if missing
            }

            // Decode the Base64-encoded ciphertext
            byte[] cipherData = Base64.getDecoder().decode(cipherText);

            // Extract salt (first 8 bytes)
            byte[] saltData = Arrays.copyOfRange(cipherData, 0, 8);

            // Use MD5 to generate the key and IV from the password and salt
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[][] keyAndIV = GenerateKeyAndIV(32, 16, 1, saltData, SECRET.getBytes(StandardCharsets.UTF_8), md5);

            SecretKeySpec key = new SecretKeySpec(keyAndIV[0], "AES");
            IvParameterSpec iv = new IvParameterSpec(keyAndIV[1]);

            // Extract the actual encrypted data (after the salt)
            byte[] encrypted = Arrays.copyOfRange(cipherData, 8, cipherData.length);

            // Initialize the cipher for decryption
            Cipher aesCBC = Cipher.getInstance("AES/CBC/PKCS5Padding");
            aesCBC.init(Cipher.DECRYPT_MODE, key, iv);

            // Decrypt the data
            byte[] decryptedData = aesCBC.doFinal(encrypted);
            decryptedText = new String(decryptedData, StandardCharsets.UTF_8);

        } catch (Exception e) {
        	
       //     e.printStackTrace();
        }
        return decryptedText;
    }

    // Generate key and IV using a combination of MD5 and the password + salt
    public static byte[][] GenerateKeyAndIV(int keyLength, int ivLength, int iterations, byte[] salt, byte[] password, MessageDigest md) {
        int digestLength = md.getDigestLength();
        int requiredLength = (keyLength + ivLength + digestLength - 1) / digestLength * digestLength;
        byte[] generatedData = new byte[requiredLength];
        int generatedLength = 0;

        try {
            md.reset();
            while (generatedLength < keyLength + ivLength) {
                if (generatedLength > 0)
                    md.update(generatedData, generatedLength - digestLength, digestLength);

                md.update(password);
                if (salt != null)
                    md.update(salt, 0, 8);

                md.digest(generatedData, generatedLength, digestLength);
                for (int i = 1; i < iterations; i++) {
                    md.update(generatedData, generatedLength, digestLength);
                    md.digest(generatedData, generatedLength, digestLength);
                }
                generatedLength += digestLength;
            }

            byte[][] result = new byte[2][];
            result[0] = Arrays.copyOfRange(generatedData, 0, keyLength); // AES key
            if (ivLength > 0)
                result[1] = Arrays.copyOfRange(generatedData, keyLength, keyLength + ivLength); // AES IV

            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            Arrays.fill(generatedData, (byte) 0); // Clean up
        }
    }

    // Main method to test the encryption and decryption
    public static void main(String[] args) {
        String plainText = "SunilDubey##05052025";
        
        // Encrypt the plaintext
        String encryptedText = encrypt(plainText);
        System.out.println("Encrypted: " + encryptedText);

        // Decrypt the ciphertext
        String decryptedText = decrypt(encryptedText);
        System.out.println("Decrypted: " + decryptedText);
    }
}
