import java.util.Scanner;

public class VigenereCipher {

    public static void main(String[] args) {

        // Scanner takes input from the user.
        Scanner sc = new Scanner(System.in);

        // Display the program heading.
        System.out.println("================================");
        System.out.println("       VIGENERE CIPHER");
        System.out.println("================================");

        // Display available operations.
        System.out.println("1. Encryption");
        System.out.println("2. Decryption");
        System.out.println("3. Exit");

        // Ask the user to select an operation.
        System.out.print("Enter your choice: ");

        // Check whether input is an integer.
        if (sc.hasNextInt()) {

            int choice = sc.nextInt();
            sc.nextLine();

            // Check the selected operation.
            if (choice == 1) {

                // Encryption section.
                System.out.print("Enter plaintext: ");
                String plaintext = sc.nextLine();

                System.out.print("Enter encryption key: ");
                String key = sc.nextLine();

                // Validate plaintext and key.
                if (VigenereValidator.isValidPlaintext(plaintext)) {

                    if (VigenereValidator.isValidKey(key)) {

                        try {

                            // Encrypt the plaintext.
                            String encryptedText =
                                    VigenereEncryption.encrypt(plaintext, key);

                            System.out.println("Ciphertext: " + encryptedText);

                        } catch (IllegalArgumentException e) {

                            System.out.println("Error: " + e.getMessage());
                        }

                    } else {

                        System.out.println("Invalid key! Use letters only.");
                    }

                } else {

                    System.out.println("Invalid plaintext! Enter some letters.");
                }

            } else if (choice == 2) {

                // Decryption section.
                System.out.print("Enter ciphertext: ");
                String cipherText = sc.nextLine();

                System.out.print("Enter decryption key: ");
                String key = sc.nextLine();

                // Validate ciphertext and key.
                if (VigenereValidator.isValidCiphertext(cipherText)) {

                    if (VigenereValidator.isValidKey(key)) {

                        try {

                            // Decrypt the ciphertext.
                            String decryptedText =
                                    VigenereDecryption.decrypt(cipherText, key);

                            System.out.println("Original text: " + decryptedText);

                        } catch (IllegalArgumentException e) {

                            System.out.println("Error: " + e.getMessage());
                        }

                    } else {

                        System.out.println("Invalid key! Use letters only.");
                    }

                } else {

                    System.out.println("Invalid ciphertext! Enter some letters.");
                }

            } else if (choice == 3) {

                // Exit the program.
                System.out.println("Thank you for using Vigenere Cipher!");

            } else {

                // Handle an invalid menu choice.
                System.out.println("Invalid choice! Select 1, 2 or 3.");
            }

        } else {

            // Handle non-numeric menu input.
            System.out.println("Invalid input! Please enter a number.");
        }

        // Close the Scanner.
        sc.close();
    }
}