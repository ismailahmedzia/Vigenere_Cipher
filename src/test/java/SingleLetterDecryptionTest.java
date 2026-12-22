import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SingleLetterDecryptionTest {

    @Test
    void testSingleLetter() {
        assertEquals("A",
                VigenereDecryption.decrypt("B", "B"));
    }

    @Test
    void testSingleLetterKey() {
        assertEquals("ABC",
                VigenereDecryption.decrypt("BCD", "B"));
    }
}
