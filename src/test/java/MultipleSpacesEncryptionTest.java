import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MultipleSpacesEncryptionTest {
    @Test
    void testMultipleSpaces() {
        assertEquals("RIJVS   UYVJN",
                VigenereEncryption.encrypt("HELLO   WORLD", "KEY"));
    }
}
