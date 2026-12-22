import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvalidDecryptionKeyTest {

    @Test
    void testEmptyKey() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS", ""));
    }

    @Test
    void testNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS", null));
    }

    @Test
    void testKeyWithNumbers() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS", "K3Y"));
    }

    @Test
    void testKeyWithSpaces() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS", "K EY"));
    }
}
