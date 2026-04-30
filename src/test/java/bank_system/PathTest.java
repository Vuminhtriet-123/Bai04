package bank_system;

import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PathTest {
    @Test
    void testWindowsSeparator() {
        // Giả định rằng separator là backslash - chỉ đúng trên Windows
        assertEquals("\\", File.separator);
    }
}