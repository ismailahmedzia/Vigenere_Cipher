import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvalidEncryptionKeyTest {

    @Test
    void testEmptyKey() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", ""));
    }

    @Test
    void testNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", null));
    }

    @Test
    void testKeyWithNumbers() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", "K3Y"));
    }

    @Test
    void testKeyWithSpaces() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", "K EY"));
    }
}
