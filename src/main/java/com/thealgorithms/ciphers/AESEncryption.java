package com.thealgorithms.ciphers;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * This example program shows how AES encryption and decryption can be done in
 * Java. Please note that secret key and encrypted text is unreadable binary and
 * hence in the following program we display it in hexadecimal format of the
 * underlying bytes.
 */
public final class AESEncryption {
    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH = 128;
    private static final int MIN_CIPHERTEXT_LENGTH = GCM_IV_LENGTH + GCM_TAG_LENGTH / Byte.SIZE;
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private AESEncryption() {
    }

    /**
     * 1. Generate a plain text for encryption 2. Get a secret key (printed in
     * hexadecimal form). In actual use this must be encrypted and kept safe.
     * The same key is required for decryption.
     */
    public static void main(String[] args) throws Exception {
        String plainText = "Hello World";
        SecretKey secKey = getSecretEncryptionKey();
        byte[] cipherText = encryptText(plainText, secKey);
        String decryptedText = decryptText(cipherText, secKey);

        System.out.println("Original Text:" + plainText);
        System.out.println("AES Key (Hex Form):" + bytesToHex(secKey.getEncoded()));
        System.out.println("Encrypted Text (Hex Form):" + bytesToHex(cipherText));
        System.out.println("Decryption successful. Decrypted text matches original: " + decryptedText.equals(plainText));
    }

    /**
     * gets the AES encryption key. In your actual programs, this should be
     * safely stored.
     *
     * @return secKey (Secret key that we encrypt using it)
     * @throws NoSuchAlgorithmException (from KeyGenrator)
     */
    public static SecretKey getSecretEncryptionKey() throws NoSuchAlgorithmException {
        KeyGenerator aesKeyGenerator = KeyGenerator.getInstance("AES");
        aesKeyGenerator.init(128); // The AES key size in number of bits
        return aesKeyGenerator.generateKey();
    }

    /**
     * Encrypts {@code plainText} (UTF-8) with AES-GCM using {@code secKey}.
     *
     * <p>Each call generates a fresh 12-byte random IV and uses an explicit 128-bit (16-byte)
     * GCM authentication tag. The returned byte array is formatted as
     * {@code IV || ciphertext || authentication tag} (a 12-byte IV followed by the ciphertext
     * and 16-byte authentication tag).
     *
     * @param plainText the plaintext string to encrypt
     * @param secKey the AES secret key used for encryption
     * @return byte array formatted as {@code IV || ciphertext || authentication tag}
     * @throws NoSuchAlgorithmException (from Cipher)
     * @throws NoSuchPaddingException (from Cipher)
     * @throws InvalidKeyException (from Cipher)
     * @throws InvalidAlgorithmParameterException (from Cipher)
     * @throws IllegalBlockSizeException (from Cipher)
     * @throws BadPaddingException (from Cipher)
     */
    public static byte[] encryptText(String plainText, SecretKey secKey) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        byte[] iv = new byte[GCM_IV_LENGTH];
        SECURE_RANDOM.nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        cipher.init(Cipher.ENCRYPT_MODE, secKey, gcmParameterSpec);
        byte[] cipherBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        ByteBuffer buffer = ByteBuffer.allocate(iv.length + cipherBytes.length);
        buffer.put(iv);
        buffer.put(cipherBytes);
        return buffer.array();
    }

    /**
     * Decrypts a payload formatted as {@code IV || ciphertext || authentication tag} using
     * {@code secKey}.
     *
     * <p>The payload must contain a 12-byte IV followed by the ciphertext and a 16-byte (128-bit)
     * GCM authentication tag (at least 28 bytes in total).
     *
     * @param byteCipherText encrypted payload formatted as {@code IV || ciphertext || authentication tag}
     * @param secKey the AES secret key used during encryption
     * @return decrypted UTF-8 plaintext string
     * @throws IllegalArgumentException if {@code byteCipherText} is {@code null} or shorter than 28 bytes
     * @throws NoSuchAlgorithmException (from Cipher)
     * @throws NoSuchPaddingException (from Cipher)
     * @throws InvalidKeyException (from Cipher)
     * @throws InvalidAlgorithmParameterException (from Cipher)
     * @throws IllegalBlockSizeException (from Cipher)
     * @throws BadPaddingException if authentication tag verification or decryption fails
     */
    public static String decryptText(byte[] byteCipherText, SecretKey secKey) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
        if (byteCipherText == null || byteCipherText.length < MIN_CIPHERTEXT_LENGTH) {
            throw new IllegalArgumentException("Ciphertext is too short");
        }
        ByteBuffer buffer = ByteBuffer.wrap(byteCipherText);
        byte[] iv = new byte[GCM_IV_LENGTH];
        buffer.get(iv);
        byte[] cipherBytes = new byte[buffer.remaining()];
        buffer.get(cipherBytes);

        Cipher decryptionCipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        decryptionCipher.init(Cipher.DECRYPT_MODE, secKey, gcmParameterSpec);
        byte[] bytePlainText = decryptionCipher.doFinal(cipherBytes);
        return new String(bytePlainText, StandardCharsets.UTF_8);
    }

    /**
     * Convert a binary byte array into readable hex form Old library is
     * deprecated on OpenJdk 11 and this is faster regarding other solution is
     * using StringBuilder
     *
     * @return hexHash
     */
    public static String bytesToHex(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & 0xFF;
            hexChars[j * 2] = HEX_ARRAY[v >>> 4];
            hexChars[j * 2 + 1] = HEX_ARRAY[v & 0x0F];
        }
        return new String(hexChars);
    }
}
