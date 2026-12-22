import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LongPlaintextTest {
    @Test
    void testLongPlaintext() {
        String result = VigenereEncryption.encrypt(
                "THIS IS A LONG PLAINTEXT MESSAGE", "SECURITY");

        assertEquals("LLKM ZA T JGRI JCIBLLIZN DMLQSKG", result);
    }
}
