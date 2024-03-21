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

import java.util.*;
import edu.yu.da.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class SpheresOfInfluenceTest {

    @DisplayName("Test the Spheres of Influence")
    @Test
    public void testOne() {
        SpheresOfInfluence s = new SpheresOfInfluence(4, 10);
        s.addInfluencer("D", 0, 7);
        s.addInfluencer("C", 1, 5);
        s.addInfluencer("Q", 2, 6);
        s.addInfluencer("A", 3, 2);
        s.addInfluencer("S", 5, 3);
        s.addInfluencer("M", 7, 3);
        s.addInfluencer("B", 9, 3);
        List<String> influencers = s.getMinimalCoverageInfluencers();
        for (String string: influencers) {
            System.out.println(string);
        }
    }

}
