package com.thealgorithms.ciphers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.SecretKey;
import org.junit.jupiter.api.Test;

public class AESEncryptionTest {

    @Test
    public void testGetSecretEncryptionKey() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        assertNotNull(key, "Secret key should not be null");
        assertEquals(128, key.getEncoded().length * 8, "Key size should be 128 bits");
    }

    @Test
    public void testEncryptText() throws Exception {
        String plainText = "Hello World";
        SecretKey secKey = AESEncryption.getSecretEncryptionKey();
        byte[] cipherText = AESEncryption.encryptText(plainText, secKey);

        assertNotNull(cipherText, "Ciphertext should not be null");
        assertTrue(cipherText.length > 0, "Ciphertext should not be empty");
    }

    @Test
    public void testDecryptText() throws Exception {
        String plainText = "Hello World";
        SecretKey secKey = AESEncryption.getSecretEncryptionKey();
        byte[] cipherText = AESEncryption.encryptText(plainText, secKey);

        // Decrypt the ciphertext
        String decryptedText = AESEncryption.decryptText(cipherText, secKey);

        assertNotNull(decryptedText, "Decrypted text should not be null");
        assertEquals(plainText, decryptedText, "Decrypted text should match the original plain text");
    }

    @Test
    public void testEncryptDecrypt() throws Exception {
        String plainText = "Hello AES!";
        SecretKey secKey = AESEncryption.getSecretEncryptionKey();

        // Encrypt the plaintext
        byte[] cipherText = AESEncryption.encryptText(plainText, secKey);

        // Decrypt the ciphertext
        String decryptedText = AESEncryption.decryptText(cipherText, secKey);

        assertEquals(plainText, decryptedText, "Decrypted text should match the original plain text");
    }

    @Test
    public void testBytesToHex() {
        byte[] bytes = new byte[] {0, 1, 15, 16, (byte) 255}; // Test with diverse byte values
        String hex = AESEncryption.bytesToHex(bytes);
        assertEquals("00010F10FF", hex, "Hex representation should match the expected value");
    }

    @Test
    public void testMultipleEncryptionsAndDecryptions() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        byte[] cipher1 = AESEncryption.encryptText("First Message", key);
        byte[] cipher2 = AESEncryption.encryptText("Second Message", key);

        assertEquals("First Message", AESEncryption.decryptText(cipher1, key));
        assertEquals("Second Message", AESEncryption.decryptText(cipher2, key));
    }

    @Test
    public void testShortCiphertextThrowsException() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        assertThrows(IllegalArgumentException.class, () -> AESEncryption.decryptText(null, key));
        assertThrows(IllegalArgumentException.class, () -> AESEncryption.decryptText(new byte[27], key));
    }

    @Test
    public void testEmptyPlaintextRoundTrip() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        byte[] cipherText = AESEncryption.encryptText("", key);

        assertEquals(28, cipherText.length, "Empty plaintext should produce 12-byte IV + 16-byte tag");
        assertEquals("", AESEncryption.decryptText(cipherText, key));
    }

    @Test
    public void testFreshRandomIvPerEncryption() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        byte[] cipher1 = AESEncryption.encryptText("Same Message", key);
        byte[] cipher2 = AESEncryption.encryptText("Same Message", key);

        assertFalse(Arrays.equals(cipher1, cipher2), "Each encryption should use a fresh random IV");
        assertEquals("Same Message", AESEncryption.decryptText(cipher1, key));
        assertEquals("Same Message", AESEncryption.decryptText(cipher2, key));
    }

    @Test
    public void testModifiedCiphertextFailsAuthentication() throws Exception {
        SecretKey key = AESEncryption.getSecretEncryptionKey();
        byte[] cipherText = AESEncryption.encryptText("Authenticated Message", key);

        byte[] modifiedCiphertext = cipherText.clone();
        modifiedCiphertext[12] ^= 0x01;
        assertThrows(AEADBadTagException.class, () -> AESEncryption.decryptText(modifiedCiphertext, key));

        byte[] modifiedTag = cipherText.clone();
        modifiedTag[modifiedTag.length - 1] ^= 0x01;
        assertThrows(AEADBadTagException.class, () -> AESEncryption.decryptText(modifiedTag, key));
    }

    @Test
    public void testDifferentKeyFailsAuthentication() throws Exception {
        SecretKey key1 = AESEncryption.getSecretEncryptionKey();
        SecretKey key2 = AESEncryption.getSecretEncryptionKey();
        byte[] cipherText = AESEncryption.encryptText("Secret Message", key1);

        assertThrows(AEADBadTagException.class, () -> AESEncryption.decryptText(cipherText, key2));
    }
}
