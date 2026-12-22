import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MultipleSpacesDecryptionTest {
    @Test
    void testMultipleSpaces() {
        assertEquals("HELLO   WORLD",
                VigenereDecryption.decrypt("RIJVS   UYVJN", "KEY"));
    }
}
