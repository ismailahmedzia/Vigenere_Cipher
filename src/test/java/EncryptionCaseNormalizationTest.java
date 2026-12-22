import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EncryptionCaseNormalizationTest {
    @Test
    void testMixedCaseInput() {
        assertEquals("RIJVS",
                VigenereEncryption.encrypt("HeLLo", "KeY"));
    }
}