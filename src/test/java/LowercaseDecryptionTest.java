import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LowercaseDecryptionTest {

    @Test
    void testLowercaseCiphertext() {
        assertEquals("HELLO",
                VigenereDecryption.decrypt("rijvs", "KEY"));
    }

    @Test
    void testLowercaseKey() {
        assertEquals("HELLO",
                VigenereDecryption.decrypt("RIJVS", "key"));
    }
}
