import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DifferentKeyEncryptionTest {
    @Test
    void testDifferentKeysProduceDifferentResults() {
        String result1 =
                VigenereEncryption.encrypt("HELLO", "KEY");

        String result2 =
                VigenereEncryption.encrypt("HELLO", "ABC");

        assertNotEquals(result1, result2);
    }
}
