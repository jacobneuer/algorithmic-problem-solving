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

    @DisplayName("Test Distribution Limits")
    @Test
    public void testTwo() {
        MatzoDistribution m = new MatzoDistribution("A", 3, "D");
        m.addWarehouse("B", 1);
        m.addWarehouse("C", 1);
        m.roadExists("A", "B", 3);
        m.roadExists("A", "C", 2);
        m.roadExists("C", "D", 3);
        m.roadExists("B", "C", 3);
        assertEquals(1, m.max());
    }

    @DisplayName("Test Exception Throwing")
    @Test
    public void testThree() {
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("A", 0, "D"));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("A", -1, "D"));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("", 1, "D"));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution(null, 1, "D"));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("A", 1, ""));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("A", 1, null));
        assertThrows(IllegalArgumentException.class, () -> new MatzoDistribution("A", 1, "A"), "Source/Destination warehouses the same");

        MatzoDistribution m = new MatzoDistribution("A", 3, "D");

        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse("", 1));
        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse(null, 1));
        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse("A", 1), "Warehouse already added");
        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse("D", 1), "Warehouse already added");
        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse("B", 0));
        assertThrows(IllegalArgumentException.class, () -> m.addWarehouse("B", -1));

        m.addWarehouse("B", 1);
        m.addWarehouse("C", 1);

        assertThrows(IllegalArgumentException.class, () -> m.roadExists("", "B", 3));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists(null, "B", 3));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", "", 3));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", null, 3));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", "B", 0));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", "B", -1));
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("Q", "B", 1), "Warehouse doesn't exist");
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", "Q", 1), "Warehouse doesn't exist");
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("C", "A", 1), "Cannot add road to source");
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("D", "B", 1), "Cannot add road from destination");

        m.roadExists("A", "B", 3);
        m.roadExists("A", "C", 2);
        m.roadExists("C", "D", 3);
        m.roadExists("B", "C", 3);

        assertThrows(IllegalArgumentException.class, () -> m.roadExists("A", "B", 1), "Road from A to B already exists");
        assertThrows(IllegalArgumentException.class, () -> m.roadExists("C", "B", 1), "Road from B to C already exists");

        assertEquals(1, m.max());
    }

    @DisplayName("Test When No Path Exists")
    @Test
    public void testFour() {
        MatzoDistribution m = new MatzoDistribution("A", 3, "D");
        assertEquals(0, m.max());
    }

    @DisplayName("Test Simple Two Vertex Graph")
    @Test
    public void testFive() {
        MatzoDistribution m = new MatzoDistribution("A", 3, "D");
        m.roadExists("A", "D", 1);
        assertEquals(1, m.max());
    }

}
