import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SingleLetterEncryptionTest {

    @Test
    void testSingleLetter() {
        assertEquals("B",
                VigenereEncryption.encrypt("A", "B"));
    }

    @Test
    void testSingleLetterKey() {
        assertEquals("BCD",
                VigenereEncryption.encrypt("ABC", "B"));
    }
}
