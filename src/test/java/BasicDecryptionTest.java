import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BasicDecryptionTest {

    @Test
    void testBasicDecryption() {
        assertEquals("HELLO",
                VigenereDecryption.decrypt("RIJVS", "KEY"));
    }
}
