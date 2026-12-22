import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CiphertextValidatorTest {

    @Test
    void testValidCiphertext() {
        assertTrue(VigenereValidator.isValidCiphertext("RIJVS"));
    }

    @Test
    void testLowercaseCiphertext() {
        assertTrue(VigenereValidator.isValidCiphertext("rijvs"));
    }

    @Test
    void testSpacesAllowed() {
        assertTrue(VigenereValidator.isValidCiphertext("RIJVS UYVJN"));
    }

    @Test
    void testNumbersRejected() {
        assertFalse(VigenereValidator.isValidCiphertext("RIJVS123"));
    }

    @Test
    void testSymbolsRejected() {
        assertFalse(VigenereValidator.isValidCiphertext("RIJVS@"));
    }

    @Test
    void testEmptyRejected() {
        assertFalse(VigenereValidator.isValidCiphertext(""));
    }

    @Test
    void testNullRejected() {
        assertFalse(VigenereValidator.isValidCiphertext(null));
    }

    @Test
    void testSpacesOnlyRejected() {
        assertFalse(VigenereValidator.isValidCiphertext("   "));
    }
}
