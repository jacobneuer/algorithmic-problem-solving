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

public class SpheresOfInfluenceTest {

    @DisplayName("Test the Spheres of Influence")
    @Test
    public void testOne() {
        SpheresOfInfluence s = new SpheresOfInfluence(3, 4);
    }

}
