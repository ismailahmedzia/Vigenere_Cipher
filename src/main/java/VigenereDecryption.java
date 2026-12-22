import java.util.Locale;

public class VigenereDecryption {

    // This method decrypts ciphertext using the Vigenere Cipher.
    public static String decrypt(String cipherText, String key) {

        // Check for null or empty ciphertext.
        if (cipherText == null || cipherText.trim().isEmpty()) {
            throw new IllegalArgumentException("Ciphertext cannot be empty.");
        }

        // Check for null or empty key.
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty.");
        }

        // Check that ciphertext contains at least one letter.
        if (!cipherText.matches("^[a-zA-Z ]+$")) {
    throw new IllegalArgumentException(
        "Ciphertext must contain English letters and spaces only."
    );
}

        // Key must contain only English alphabet letters.
        if (!key.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Key must contain only letters.");
        }

        // Convert ciphertext and key into uppercase.
        cipherText = cipherText.toUpperCase(Locale.ROOT);
        key = key.toUpperCase(Locale.ROOT);

        // Store the decrypted result.
        StringBuilder originalText = new StringBuilder();

        // Track the current key position.
        int keyIndex = 0;

        // Read every character of ciphertext.
        for (int i = 0; i < cipherText.length(); i++) {

            char cipherChar = cipherText.charAt(i);

            // Decrypt English alphabet letters only.
            if (cipherChar >= 'A' && cipherChar <= 'Z') {

                // Convert ciphertext letter into a number (0-25).
                int cipherValue = cipherChar - 'A';

                // Get the corresponding key character.
                char keyChar = key.charAt(keyIndex % key.length());

                // Convert key character into a number (0-25).
                int keyValue = keyChar - 'A';

                // Apply the Vigenere decryption formula.
                int decryptedValue = (cipherValue - keyValue + 26) % 26;

                // Convert the result into an alphabet letter.
                char decryptedChar = (char) (decryptedValue + 'A');

                // Add decrypted character to the result.
                originalText.append(decryptedChar);

                // Move to the next key character.
                keyIndex++;

            } else {

                // Preserve spaces, numbers and special characters.
                originalText.append(cipherChar);
            }
        }

        // Return the final decrypted text.
        return originalText.toString();
    }
}