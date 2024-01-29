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

import edu.yu.da.Dijkstra;
import edu.yu.da.DirectedEdge;
import edu.yu.da.EdgeWeightedDigraph;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.*;

public class ThereAndBackAgainTest {

    @DisplayName("Test Dijkstra")
    @Test
    public void testOne() {
        EdgeWeightedDigraph graph = new EdgeWeightedDigraph(8);

        DirectedEdge edge1 = new DirectedEdge(0, 1, 2);
        DirectedEdge edge11 = new DirectedEdge(1, 0, 2);

        DirectedEdge edge2 = new DirectedEdge(1, 2, 1);
        DirectedEdge edge12 = new DirectedEdge(2, 1, 1);

        DirectedEdge edge3 = new DirectedEdge(1, 4, 3);
        DirectedEdge edge13 = new DirectedEdge(4, 1, 3);

        DirectedEdge edge4 = new DirectedEdge(3, 5, 5);
        DirectedEdge edge14 = new DirectedEdge(5, 3, 5);

        DirectedEdge edge5 = new DirectedEdge(4, 5, 5);
        DirectedEdge edge15 = new DirectedEdge(5, 4, 5);

        DirectedEdge edge6 = new DirectedEdge(4, 6, 10);
        DirectedEdge edge16 = new DirectedEdge(6, 4, 10);

        DirectedEdge edge7 = new DirectedEdge(5, 6, 1);
        DirectedEdge edge17 = new DirectedEdge(6, 5, 1);

        DirectedEdge edge8 = new DirectedEdge(6, 7, 3);
        DirectedEdge edge18 = new DirectedEdge(7, 6, 3);

        DirectedEdge edge9 = new DirectedEdge(2, 3, 2);
        DirectedEdge edge19 = new DirectedEdge(3, 2, 2);

        graph.addEdge(edge1);
        graph.addEdge(edge2);
        graph.addEdge(edge3);
        graph.addEdge(edge4);
        graph.addEdge(edge5);
        graph.addEdge(edge6);
        graph.addEdge(edge7);
        graph.addEdge(edge8);
        graph.addEdge(edge9);

        graph.addEdge(edge11);
        graph.addEdge(edge12);
        graph.addEdge(edge13);
        graph.addEdge(edge14);
        graph.addEdge(edge15);
        graph.addEdge(edge16);
        graph.addEdge(edge17);
        graph.addEdge(edge18);
        graph.addEdge(edge19);

        Dijkstra dijkstra = new Dijkstra(graph, 0);
        for (DirectedEdge e: dijkstra.pathTo(7)) {
            System.out.println(e);
        }
    }

}
