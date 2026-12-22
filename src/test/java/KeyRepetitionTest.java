import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KeyRepetitionTest {

    @Test
    void testKeyLongerThanPlaintext() {
        assertEquals("RIJ",
                VigenereEncryption.encrypt("HEL", "KEYWORD"));
    }

    @Test
    void testSameLetterKey() {
        assertEquals("ABC",
                VigenereEncryption.encrypt("ABC", "A"));
    }
}
