import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NumberKeyEncryptionTest {

    @Test
    void testNumberInKeyRejected() {

        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", "KEY123"));
    }
}