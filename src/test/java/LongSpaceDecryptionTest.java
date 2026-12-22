import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LongSpaceDecryptionTest {

    @Test
    void testLongCiphertextWithSpaces() {

        String ciphertext = "LLKM ZA T JGRI JCIBLLIZN DMLQSKG";
        String key = "SECURITY";

        String result =
                VigenereDecryption.decrypt(ciphertext, key);

        assertEquals("THIS IS A LONG PLAINTEXT MESSAGE", result);
    }
}