Vigenère Cipher in Java

1. Project Overview

The Vigenère Cipher is a classical encryption technique that uses a keyword to encrypt and decrypt alphabetic text.

This project implements the Vigenère Cipher using Java. It allows users to encrypt plaintext into ciphertext and decrypt ciphertext back into readable plaintext using a secret key.

The application is console-based and provides a simple menu for selecting encryption or decryption.

2. Project Objectives

- To understand the working of the Vigenère Cipher.
- To implement encryption and decryption using Java.
- To understand key-based encryption.
- To validate user input.
- To handle uppercase and lowercase English letters.
- To preserve spaces in messages.
- To test the application using JUnit 5.

3. Technologies Used

- Programming Language: Java
- Java Version: 21
- Build Tool: Apache Maven
- Testing Framework: JUnit 5
- IDE: Visual Studio Code

4. Features

- Encryption of plaintext into ciphertext.
- Decryption of ciphertext into plaintext.
- Key-based encryption and decryption.
- Supports uppercase and lowercase English letters.
- Converts input letters to uppercase.
- Preserves spaces between words.
- Ignores spaces when moving through the encryption key.
- Validates plaintext, ciphertext, and keys.
- Rejects numbers and special characters.
- Handles empty and invalid inputs.
- Includes automated unit tests.

5. How Vigenère Cipher Works

The Vigenère Cipher uses a repeating keyword to encrypt a message.

Each plaintext letter is combined with a corresponding key letter using modular arithmetic.

Encryption Formula

C = (P + K) mod 26

Where:

- C = Ciphertext value
- P = Plaintext value
- K = Key value

Decryption Formula

P = (C - K + 26) mod 26

Where:

- P = Plaintext value
- C = Ciphertext value
- K = Key value

Letters are assigned values from 0 to 25, where A = 0 and Z = 25.

Example

Plaintext: HELLO

Key: KEY

Encrypted Text: RIJVS

Decrypted Text: HELLO

6. Project Structure

Vigenere_Cipher/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── VigenereCipher.java
│   │       ├── VigenereEncryption.java
│   │       ├── VigenereDecryption.java
│   │       └── VigenereValidator.java
│   │
│   └── test/
│       └── java/
│           └── Individual JUnit Test Files
│
├── evidence/
│   └── Test execution screenshots
│
├── target/
│
├── pom.xml
└── README.md

7. Main Java Classes

VigenereCipher.java

Contains the main method and console menu. It allows users to select encryption, decryption, or exit.

VigenereEncryption.java

Contains the encryption method that converts plaintext into ciphertext using the Vigenère algorithm.

VigenereDecryption.java

Contains the decryption method that converts ciphertext back into plaintext.

VigenereValidator.java

Validates plaintext, ciphertext, and encryption/decryption keys before processing.

8. Input Validation

The application applies the following validation rules:

- Plaintext must contain English letters and may contain spaces.
- Ciphertext must contain English letters and may contain spaces.
- The key must contain English letters only.
- Empty inputs are not accepted.
- Numbers and special characters are rejected.
- At least one letter must be present in plaintext and ciphertext.

9. How to Run the Project

Requirements

- Java Development Kit (JDK) 21
- Apache Maven 3.10.3
- Visual Studio Code or another Java IDE

Run the Application

1. Open the project folder in Visual Studio Code.
2. Open the terminal.
3. Compile the project using Maven:

mvn compile

4. Run the "VigenereCipher.java" main class from your IDE.

Run JUnit Tests

Execute the following command in the project directory:

mvn test

Maven will compile the project and execute the automated test cases.

10. Testing

JUnit 5 is used to test the encryption, decryption, validation, and input-handling functionality.

The project includes 67 test methods covering different scenarios, including:

- Basic encryption and decryption.
- Uppercase and lowercase handling.
- Space preservation.
- Key repetition.
- Single-letter messages.
- Long messages.
- Different encryption keys.
- Empty inputs.
- Invalid characters.
- Number handling.
- Plaintext, ciphertext, and key validation.

Test Results

- Total tests: 67
- Passed: 67
- Failed: 0
- Errors: 0
- Skipped: 0

Build Status: BUILD SUCCESS

11. Limitations

- Supports only the English alphabet (A–Z).
- Numbers and special characters are not supported.
- The application is console-based.
- The cipher is intended for educational purposes and is not suitable for protecting sensitive real-world information.

12. Future Improvements

- Develop a graphical user interface (GUI).
- Support additional character sets.
- Improve user interaction.
- Add more testing scenarios.

13. Conclusion

The Vigenère Cipher project successfully demonstrates the implementation of a classical encryption and decryption algorithm using Java.

It provides key-based encryption, input validation, space preservation, and automated testing using JUnit 5.

The project helps demonstrate basic cryptographic concepts, Java programming, exception handling, and software testing.