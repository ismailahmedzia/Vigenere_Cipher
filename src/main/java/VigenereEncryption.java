import java.util.Locale;

public class VigenereEncryption {

    // This method encrypts plaintext using the Vigenere Cipher.
    public static String encrypt(String plaintext, String key) {

        // Check for null or empty plaintext.
        if (plaintext == null || plaintext.trim().isEmpty()) {
            throw new IllegalArgumentException("Plaintext cannot be empty.");
        }

        // Check for null or empty key.
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty.");
        }

        // Check that plaintext contains at least one letter.
        if (!plaintext.matches("^[a-zA-Z ]+$")) {
    throw new IllegalArgumentException(
        "Plaintext must contain English letters and spaces only."
    );

        }

        // Key must contain only English alphabet letters.
        if (!key.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Key must contain only letters.");
        }

        // Convert plaintext and key into uppercase.
        plaintext = plaintext.toUpperCase(Locale.ROOT);
        key = key.toUpperCase(Locale.ROOT);

        // Store the encrypted result.
        StringBuilder cipherText = new StringBuilder();

        // Track the current key position.
        int keyIndex = 0;

        // Read every character of plaintext.
        for (int i = 0; i < plaintext.length(); i++) {

            char plainChar = plaintext.charAt(i);

            // Encrypt English alphabet letters only.
            if (plainChar >= 'A' && plainChar <= 'Z') {

                // Convert plaintext letter into a number (0-25).
                int plainValue = plainChar - 'A';

                // Get the corresponding key character.
                char keyChar = key.charAt(keyIndex % key.length());

                // Convert key character into a number (0-25).
                int keyValue = keyChar - 'A';

                // Apply the Vigenere encryption formula.
                int encryptedValue = (plainValue + keyValue) % 26;

                // Convert the result into an alphabet letter.
                char encryptedChar = (char) (encryptedValue + 'A');

                // Add encrypted character to the result.
                cipherText.append(encryptedChar);

                // Move to the next key character.
                keyIndex++;

            } else {

                // Preserve spaces, numbers and special characters.
                cipherText.append(plainChar);
            }
        }

        // Return the final encrypted text.
        return cipherText.toString();
    }
}