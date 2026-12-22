import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpecialCharacterKeyTest {
    @Test
    void testSpecialCharacterInKeyRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> VigenereEncryption.encrypt("HELLO", "KEY@"));
    }
}
