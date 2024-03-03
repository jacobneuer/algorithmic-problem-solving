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

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class PickAYeshivaTest {

    @DisplayName("Find The Best Yeshiva!")
    @Test
    public void testOne() {
        double[] facultyRatios =   {1, 4, 2};
        double[] cookingRankings = {4, 1, 2};
        PickAYeshiva yeshivaSelector = new PickAYeshiva(facultyRatios, cookingRankings);
        System.out.println(Arrays.toString(yeshivaSelector.getCookingRankings()));
        System.out.println(Arrays.toString(yeshivaSelector.getFacultyRatioRankings()));
    }

    @DisplayName("Eliminates Definitely Bad Yeshivas")
    @Test
    public void testTwo() {
        double[] facultyRatios =   {1, 4, 5};
        double[] cookingRankings = {4, 1, 2};
        PickAYeshiva yeshivaSelector = new PickAYeshiva(facultyRatios, cookingRankings);
        System.out.println(Arrays.toString(yeshivaSelector.getFacultyRatioRankings()));
        System.out.println(Arrays.toString(yeshivaSelector.getCookingRankings()));
    }

    @DisplayName("Test Empty Set of Points")
    @Test
    public void testThree() {
        double[] facultyRatios =   {1};
        double[] cookingRankings = {2};
        PickAYeshiva yeshivaSelector = new PickAYeshiva(facultyRatios, cookingRankings);
        System.out.println(Arrays.toString(yeshivaSelector.getFacultyRatioRankings()));
        System.out.println(Arrays.toString(yeshivaSelector.getCookingRankings()));
    }

}
