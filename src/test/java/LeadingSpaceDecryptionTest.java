import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LeadingSpaceDecryptionTest {
    @Test
    void testLeadingSpace() {
        assertEquals(" HELLO",
                VigenereDecryption.decrypt(" RIJVS", "KEY"));
    }
}
