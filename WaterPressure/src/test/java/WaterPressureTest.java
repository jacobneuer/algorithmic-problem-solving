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

    @DisplayName("Throw Exception If Edge Already Exists Between Two Vertices")
    @Test
    public void testFour() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        assertThrows(IllegalArgumentException.class, () -> wp.addBlockage("0", "1", 1));
    }

    @DisplayName("Return 0 If No Pipes Were Added")
    @Test
    public void testFive() {
        WaterPressure wp = new WaterPressure("0");
        assertEquals(0.0, wp.minAmount());
    }

    @DisplayName("Test Edge Case Where Both Input Pumps Are Needed")
    @Test
    public void testSix() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        wp.addBlockage("2", "1", 3);
        wp.addBlockage("1", "3", 2);
        assertEquals(-1.0, wp.minAmount());
        wp.addSecondInputPump("2");
        assertEquals(2.0, wp.minAmount());
    }

    @DisplayName("Test Graph With Cycle")
    @Test
    public void testSeven() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 5);
        wp.addBlockage("1", "0", 1);
        wp.addBlockage("1", "2", 100);
        wp.addBlockage("2", "1", 3);
        wp.addBlockage("2", "3", 5);
        wp.addBlockage("3", "0", 5);
        assertEquals(100.0, wp.minAmount());
        wp.addSecondInputPump("2");
        assertEquals(5.0, wp.minAmount());
    }

    @DisplayName("Test Adding Both Pumps Before Asking for Min")
    @Test
    public void testEight() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 5);
        wp.addBlockage("1", "0", 1);
        wp.addBlockage("1", "2", 100);
        wp.addBlockage("2", "1", 3);
        wp.addBlockage("2", "3", 5);
        wp.addBlockage("3", "0", 5);
        wp.addSecondInputPump("2");
        assertEquals(5.0, wp.minAmount());
    }

    @DisplayName("Test Initial Pump Not Included")
    @Test
    public void testNine() {
        WaterPressure wp = new WaterPressure("12");
        wp.addBlockage("0", "1", 5);
        wp.addBlockage("1", "0", 1);
        wp.addBlockage("1", "2", 100);
        wp.addBlockage("2", "1", 3);
        wp.addBlockage("2", "3", 5);
        wp.addBlockage("3", "0", 5);
        assertEquals(-1.0, wp.minAmount());
    }

    @DisplayName("Test Initial Pump Not Included, But Second One is Valid")
    @Test
    public void testTen() {
        WaterPressure wp = new WaterPressure("1");
        wp.addBlockage("4", "3", 5);
        wp.addBlockage("3", "2", 1);
        assertEquals(-1.0, wp.minAmount());
        wp.addSecondInputPump("4");
        assertEquals(5.0, wp.minAmount());
    }

    @DisplayName("Throw Exception If Second Pump Is Same As OG Pump")
    @Test
    public void testEleven() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        assertThrows(IllegalArgumentException.class, () -> wp.addSecondInputPump("0"));
    }

    @DisplayName("Throw ISE Exception If Edge Added After MinAmount Was Called")
    @Test
    public void testTwelve() {
        WaterPressure wp = new WaterPressure("0");
        wp.addBlockage("0", "1", 1);
        wp.minAmount();
        assertThrows(IllegalStateException.class, () -> wp.addBlockage("0", "2", 21));
    }



}
