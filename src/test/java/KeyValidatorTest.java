import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KeyValidatorTest {

    @Test
    void testValidKey() {
        assertTrue(VigenereValidator.isValidKey("KEY"));
    }

    @Test
    void testLowercaseKey() {
        assertTrue(VigenereValidator.isValidKey("key"));
    }

    @Test
    void testNumbersRejected() {
        assertFalse(VigenereValidator.isValidKey("K3Y"));
    }

    @Test
    void testSpacesRejected() {
        assertFalse(VigenereValidator.isValidKey("K EY"));
    }

    @Test
    void testSymbolsRejected() {
        assertFalse(VigenereValidator.isValidKey("KEY@"));
    }

    @Test
    void testEmptyRejected() {
        assertFalse(VigenereValidator.isValidKey(""));
    }

    @Test
    void testNullRejected() {
        assertFalse(VigenereValidator.isValidKey(null));
    }

    @Test
    void testSpacesOnlyRejected() {
        assertFalse(VigenereValidator.isValidKey("   "));
    }
}
