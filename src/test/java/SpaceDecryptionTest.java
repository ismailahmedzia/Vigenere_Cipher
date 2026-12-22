import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpaceDecryptionTest {

    @Test
    void testSpacesArePreserved() {
        assertEquals("HELLO WORLD",
                VigenereDecryption.decrypt("RIJVS UYVJN", "KEY"));
    }
}
