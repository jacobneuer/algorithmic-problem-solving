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
        assertEquals(5.75, btps.cheapestPrice(3));
        assertEquals(5.75, btps.cheapestPrice(2));
        assertEquals(5.75, btps.cheapestPrice(4));
        btps.cheapestPrice(21);
        System.out.println(btps.optimalDecisions());
    }

    @DisplayName("Leff Test Case")
    @Test
    public void testTwo() {
        BeatThePricingSchemes btps = new BeatThePricingSchemes(2.00);
        btps.addPricingScheme(7.50, 5);
        assertEquals(7.50, btps.cheapestPrice(4));
        assertEquals(9.50, btps.cheapestPrice(6));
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

}
