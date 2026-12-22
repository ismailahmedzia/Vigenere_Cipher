import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvalidCiphertextTest {

    @Test
    void testEmptyCiphertext() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("", "KEY"));
    }

    @Test
    void testNullCiphertext() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt(null, "KEY"));
    }

    @Test
    void testNumbersRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS123", "KEY"));
    }

    @Test
    void testSpecialCharactersRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("RIJVS@", "KEY"));
    }

    @Test
    void testSpacesOnlyRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereDecryption.decrypt("   ", "KEY"));
    }
}
