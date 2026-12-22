public class VigenereValidator {

    // Validates plaintext.
    public static boolean isValidPlaintext(String plaintext) {

        if (plaintext == null || plaintext.trim().isEmpty()) {
            return false;
        }

        return plaintext.matches("^[a-zA-Z ]+$");
    }

    // Validates ciphertext.
    public static boolean isValidCiphertext(String cipherText) {

        if (cipherText == null || cipherText.trim().isEmpty()) {
            return false;
        }

        return cipherText.matches("^[a-zA-Z ]+$");
    }

    // Validates the encryption/decryption key.
    public static boolean isValidKey(String key) {

        if (key == null || key.trim().isEmpty()) {
            return false;
        }

        return key.matches("^[a-zA-Z]+$");
    }
}