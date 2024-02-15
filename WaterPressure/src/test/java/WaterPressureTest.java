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

        import java.util.Collections;
        import java.util.Map;

        import static org.junit.jupiter.api.Assertions.*;
        import static org.junit.jupiter.api.Assertions.assertEquals;

public class WaterPressureTest {

    @DisplayName("Test Water Pressure")
    @Test
    public void testOne() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        wp.addBlockage("0", "3", 3);
        wp.addBlockage("0", "4", 2);
        wp.addBlockage("1", "2", 1);
        wp.addBlockage("2", "3", 2);
        wp.addBlockage("2", "6", 2);
        wp.addBlockage("3", "4", 1);
        wp.addBlockage("4", "5", 2);
        wp.addBlockage("5", "3", 6);
        wp.addBlockage("5", "7", 2);
        wp.addBlockage("6", "7", 3);
        wp.addBlockage("7", "8", 4);
        wp.addBlockage("8", "9", 3);
        assertEquals(4.0, wp.minAmount());
        wp.addSecondInputPump("8");
        assertEquals(3.0, wp.minAmount());
    }
    @DisplayName("Test Scale")
    @Test
    public void testTwo() {
        WaterPressureBase wp = new WaterPressure("a");
        for (int i = 0; i < 1000000; i++) {
            String pumpName = "pump" + i;
            wp.addBlockage("a", pumpName, 1.0);
        }
        assertEquals(1.0, wp.minAmount());
    }
    @DisplayName("Test No Solution")
    @Test
    public void testThree() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        wp.addBlockage("0", "3", 3);
        wp.addBlockage("0", "4", 2);
        wp.addBlockage("1", "2", 1);
        wp.addBlockage("2", "3", 2);
        wp.addBlockage("2", "6", 2);
        wp.addBlockage("3", "4", 1);
        wp.addBlockage("4", "5", 2);
        wp.addBlockage("5", "3", 6);
        wp.addBlockage("5", "7", 2);
        wp.addBlockage("6", "7", 3);
        //wp.addBlockage("7", "8", 4);
        wp.addBlockage("8", "9", 3);
        assertEquals(-1.0, wp.minAmount());
        wp.addSecondInputPump("2");
        assertEquals(-1.0, wp.minAmount());
    }
}
