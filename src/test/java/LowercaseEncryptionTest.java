import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LowercaseEncryptionTest {

    @Test
    void testLowercasePlaintext() {
        assertEquals("RIJVS",
                VigenereEncryption.encrypt("hello", "KEY"));
    }

    @Test
    void testLowercaseKey() {
        assertEquals("RIJVS",
                VigenereEncryption.encrypt("HELLO", "key"));
    }
}
