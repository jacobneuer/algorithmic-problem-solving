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

import edu.yu.da.BeatThePricingSchemes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BeatThePricingSchemesTest {

    @DisplayName("Test Accuracy of Finding Price")
    @Test
    public void testOne() {
        BeatThePricingSchemes btps = new BeatThePricingSchemes(3.50);
        btps.addPricingScheme(7.50, 2);
        btps.addPricingScheme(10.00, 7);
        btps.addPricingScheme(5.75, 5);
        btps.addPricingScheme(7.75, 5);
        assertEquals(5.75, btps.cheapestPrice(3));
        assertEquals(5.75, btps.cheapestPrice(2));
        assertEquals(5.75, btps.cheapestPrice(4));
        btps.cheapestPrice(91);
        System.out.println(btps.optimalDecisions());
    }

    @DisplayName("Leff Test Case")
    @Test
    public void testTwo() {
        BeatThePricingSchemes btps = new BeatThePricingSchemes(2.00);
        btps.addPricingScheme(7.50, 5);
        assertEquals(7.50, btps.cheapestPrice(4));
        System.out.println(btps.optimalDecisions());
        assertEquals(9.50, btps.cheapestPrice(6));
        System.out.println(btps.optimalDecisions());
        assertEquals(11.50, btps.cheapestPrice(7));
        System.out.println(btps.optimalDecisions());
        assertEquals(13.50, btps.cheapestPrice(8));
        System.out.println(btps.optimalDecisions());
    }

    @DisplayName("Edge Case Exceptions")
    @Test
    public void testThree() {
        assertThrows(IllegalArgumentException.class, () -> new BeatThePricingSchemes(0.00));
        assertThrows(IllegalArgumentException.class, () -> new BeatThePricingSchemes(-10.00));
        BeatThePricingSchemes b = new BeatThePricingSchemes(2.00);
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(0, 1));
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(-1, 1));
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(1, 0));
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(1, -1));
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(1, 101));
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        b.addPricingScheme(1,1);
        assertThrows(IllegalArgumentException.class, () -> b.addPricingScheme(1, 1));
        assertThrows(IllegalArgumentException.class, () -> b.cheapestPrice(101));
        assertThrows(IllegalArgumentException.class, () -> b.cheapestPrice(0));
        assertThrows(IllegalArgumentException.class, () -> b.cheapestPrice(-10));
    }

    @DisplayName("Edge Case Add 100")
    @Test
    public void testFour() {
        BeatThePricingSchemes btps = new BeatThePricingSchemes(2.00);
        btps.addPricingScheme(2.50, 100);
        btps.addPricingScheme(2.50, 10);
        btps.addPricingScheme(2.50, 13);
        btps.addPricingScheme(2.50, 14);
        btps.addPricingScheme(2.50, 17);
        btps.addPricingScheme(2.50, 20);
        btps.addPricingScheme(2.50, 53);
        btps.addPricingScheme(2.50, 11);
        btps.addPricingScheme(2.50, 19);
        btps.addPricingScheme(2.50, 30);
        btps.addPricingScheme(2.50, 50);
        btps.addPricingScheme(2.50, 51);
        btps.addPricingScheme(2.50, 12);
        btps.addPricingScheme(2.50, 72);
        btps.addPricingScheme(2.50, 93);
        btps.addPricingScheme(2.50, 30);
        btps.addPricingScheme(2.50, 12);
        btps.addPricingScheme(2.50, 74);
        btps.addPricingScheme(2.50, 12);
        btps.addPricingScheme(2.50, 73);
        assertEquals(2.50, btps.cheapestPrice(99));
        System.out.println(btps.optimalDecisions());
    }

}
