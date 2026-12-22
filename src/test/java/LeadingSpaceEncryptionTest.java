import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LeadingSpaceEncryptionTest {
    @Test
    void testLeadingSpace() {
        assertEquals(" RIJVS",
                VigenereEncryption.encrypt(" HELLO", "KEY"));
    }
}
