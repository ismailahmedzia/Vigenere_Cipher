import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpaceEncryptionTest {

    @Test
    void testSpacesArePreserved() {
        assertEquals("RIJVS UYVJN",
                VigenereEncryption.encrypt("HELLO WORLD", "KEY"));
    }
}
