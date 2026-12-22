import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlaintextValidatorTest {

    @Test
    void testValidPlaintext() {
        assertTrue(VigenereValidator.isValidPlaintext("HELLO"));
    }

    @Test
    void testLowercasePlaintext() {
        assertTrue(VigenereValidator.isValidPlaintext("hello"));
    }

    @Test
    void testSpacesAllowed() {
        assertTrue(VigenereValidator.isValidPlaintext("HELLO WORLD"));
    }

    @Test
    void testNumbersRejected() {
        assertFalse(VigenereValidator.isValidPlaintext("HELLO123"));
    }

    @Test
    void testSymbolsRejected() {
        assertFalse(VigenereValidator.isValidPlaintext("HELLO@"));
    }

    @Test
    void testEmptyRejected() {
        assertFalse(VigenereValidator.isValidPlaintext(""));
    }

    @Test
    void testNullRejected() {
        assertFalse(VigenereValidator.isValidPlaintext(null));
    }

    @Test
    void testSpacesOnlyRejected() {
        assertFalse(VigenereValidator.isValidPlaintext("   "));
    }
}
