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

    @DisplayName("Test Accuracy of Prim")
    @Test
    public void testOne() {
        BeatThePricingSchemes btps = new BeatThePricingSchemes(3.50);
        btps.addPricingScheme(5.75, 5);
        btps.addPricingScheme(7.50, 2);
        btps.addPricingScheme(10.00, 7);
        System.out.println(btps.howToSum(105));
    }

}
