import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecryptionCaseNormalizationTest {


    @Test
    void testMixedCaseCiphertext() {

        String result =
                VigenereDecryption.decrypt("RiJvS", "KEY");

        assertEquals("HELLO", result);
    }
}