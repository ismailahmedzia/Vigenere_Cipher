import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvalidPlaintextTest {

    @Test
    void testEmptyPlaintext() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("", "KEY"));
    }

    @Test
    void testNullPlaintext() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt(null, "KEY"));
    }

    @Test
    void testNumbersRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO123", "KEY"));
    }

    @Test
    void testSpecialCharactersRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO@", "KEY"));
    }

    @Test
    void testSpacesOnlyRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("   ", "KEY"));
    }
}