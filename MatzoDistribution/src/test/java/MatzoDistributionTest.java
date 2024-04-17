/*
Example Tests:
        assertEquals - assertEquals(4, calculator.multiply(2, 2),"optional failure message");
        assertNotEquals - assertNotEquals(3, calculator.multiply(2, 2),"optional failure message");
        assertTrue - assertTrue('a' < 'b', () → "optional failure message");
        assertFalse - assertFalse('a' > 'b', () → "optional failure message");
        assertNotNull - assertNotNull(yourObject, "optional failure message");
        assertNull - assertNull(yourObject, "optional failure message");
        assertThrows - assertThrows(IllegalArgumentException.class, () -> user.setAge("23"));
        disable test - @Disabled/@Disabled("Why Disabled")
*/

import edu.yu.da.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class MatzoDistributionTest {

    @DisplayName("Testing FF")
    @Test
    public void testOne() {
        MatzoDistribution m = new MatzoDistribution("A", 3, "D");
        m.addWarehouse("B", 2);
        m.addWarehouse("C", 3);
        m.roadExists("A", "B", 1);
        m.roadExists("A", "C", 2);
        m.roadExists("B", "D", 3);
        m.roadExists("C", "D", 4);
        m.roadExists("B", "C", 5);
        assertEquals(3, m.max());
    }

}
