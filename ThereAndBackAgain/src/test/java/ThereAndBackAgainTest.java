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
import org.junit.jupiter.api.function.Executable;

import java.util.Collections;
import java.util.Iterator;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ThereAndBackAgainTest {

    @DisplayName("Test Dijkstra")
    @Test
    public void testOne() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();

        DirectedEdge edge1 = new DirectedEdge(0, 1, 2);
        DirectedEdge edge11 = new DirectedEdge(1, 0, 2);

        DirectedEdge edge2 = new DirectedEdge(1, 2, 1);
        DirectedEdge edge12 = new DirectedEdge(2, 1, 1);

        DirectedEdge edge3 = new DirectedEdge(1, 4, 3);
        DirectedEdge edge13 = new DirectedEdge(4, 1, 3);

        DirectedEdge edge4 = new DirectedEdge(3, 5, 50);
        DirectedEdge edge14 = new DirectedEdge(5, 3, 50);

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

        DirectedEdge edge111 = new DirectedEdge(0, 8, 100);
        DirectedEdge edge112 = new DirectedEdge(8, 0, 100);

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

        graph.addEdge(edge111);
        graph.addEdge(edge112);

        Dijkstra dijkstra = new Dijkstra(graph, 0);
        for (DirectedEdge e: dijkstra.pathTo(7)) {
            System.out.println(e);
        }
        IndexMaxPQ<Double> maxPQ = dijkstra.maxPQ();
        int i = maxPQ.delMax();
        System.out.println(i);
    }
    @DisplayName("Test New Graph Class")
    @Test
    public void testTwo() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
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

        assertEquals(graph.V(), 8);
        assertEquals(graph.E(), 18);
        assertEquals(graph.outdegree(4), 3);
        assertEquals(graph.indegree(4), 3);
        System.out.println(graph);
    }

    @DisplayName("Test Max PQ")
    @Test
    public void testThree() {
        IndexMaxPQ<Double> maxPQ = new IndexMaxPQ<>(10);
        maxPQ.insert(0, 5.0);
        maxPQ.insert(2, 3.0);
        maxPQ.insert(7, 2.0);
        maxPQ.decreaseKey(0, 2.4);
        int i = maxPQ.delMax();
        System.out.println(i);
    }

    @DisplayName("Testing ThereAndBackAgain")
    @Test
    public void testFour() {
        ThereAndBackAgain thereAndBackAgain = new ThereAndBackAgain("a");

        thereAndBackAgain.addEdge("a", "1", 2);
        thereAndBackAgain.addEdge("1", "b", 100);
        thereAndBackAgain.addEdge("1", "c", 1);
        thereAndBackAgain.addEdge("c", "a", 1);
        thereAndBackAgain.addEdge("1", "2", 1);
        thereAndBackAgain.addEdge("2", "3", 2);
        thereAndBackAgain.addEdge("1", "4", 3);
        thereAndBackAgain.addEdge("3", "5", 5);
        thereAndBackAgain.addEdge("4", "5", 5);
        thereAndBackAgain.addEdge("4", "6", 10);
        thereAndBackAgain.addEdge("5", "6", 1);
        thereAndBackAgain.addEdge("6", "7", 3);

        thereAndBackAgain.doIt();
        assertEquals("b", thereAndBackAgain.goalVertex());
        assertEquals(102.0, thereAndBackAgain.goalCost());
        System.out.println(thereAndBackAgain.getOneLongestPath());
        System.out.println(thereAndBackAgain.getOtherLongestPath());
    }

    @DisplayName("Testing ThereAndBackAgain With No Solution")
    @Test
    public void testFive() {
        ThereAndBackAgain thereAndBackAgain = new ThereAndBackAgain("0");

        thereAndBackAgain.addEdge("0", "1", 2);
        thereAndBackAgain.addEdge("1", "2", 1);
        thereAndBackAgain.addEdge("2", "3", 2);
        thereAndBackAgain.addEdge("1", "4", 3);
        thereAndBackAgain.addEdge("3", "5", 5);
        thereAndBackAgain.addEdge("4", "6", 10);
        thereAndBackAgain.addEdge("5", "6", 1);
        thereAndBackAgain.addEdge("6", "7", 3);
        thereAndBackAgain.addEdge("8", "9", 1000);
        assertThrows(IllegalArgumentException.class, ()-> thereAndBackAgain.addEdge("7", "6", 5) );

        thereAndBackAgain.doIt();
        assertNull(thereAndBackAgain.goalVertex());
        assertEquals(0.0, thereAndBackAgain.goalCost());
        assertEquals(Collections.EMPTY_LIST, thereAndBackAgain.getOneLongestPath());
        assertEquals(Collections.EMPTY_LIST, thereAndBackAgain.getOtherLongestPath());
        assertThrows(IllegalStateException.class, ()-> thereAndBackAgain.doIt() );

    }

}
