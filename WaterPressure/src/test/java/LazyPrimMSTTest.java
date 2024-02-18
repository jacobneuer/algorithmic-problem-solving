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

public class LazyPrimMSTTest {

    @DisplayName("Test Accuracy of Prim")
    @Test
    public void testOne() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
        DirectedEdge e1 = new DirectedEdge(0, 1, 1);
        graph.addEdge(e1);
        DirectedEdge e2 = new DirectedEdge(0, 3, 3);
        graph.addEdge(e2);
        DirectedEdge e3 = new DirectedEdge(0, 4, 4);
        graph.addEdge(e3);
        DirectedEdge e4 = new DirectedEdge(1, 2, 1);
        graph.addEdge(e4);
        DirectedEdge e5 = new DirectedEdge(2, 3, 2);
        graph.addEdge(e5);
        DirectedEdge e6 = new DirectedEdge(2, 6, 2);
        graph.addEdge(e6);
        DirectedEdge e7 = new DirectedEdge(3, 4, 1);
        graph.addEdge(e7);
        DirectedEdge e8 = new DirectedEdge(4, 5, 2);
        graph.addEdge(e8);
        DirectedEdge e9 = new DirectedEdge(5, 3, 6);
        graph.addEdge(e9);
        DirectedEdge e10 = new DirectedEdge(5, 7, 2);
        graph.addEdge(e10);
        DirectedEdge e11 = new DirectedEdge(6, 7, 3);
        graph.addEdge(e11);
        DirectedEdge e12 = new DirectedEdge(7, 8, 4);
        graph.addEdge(e12);
        DirectedEdge e13 = new DirectedEdge(8, 9, 3);
        graph.addEdge(e13);
        LazyPrimMST prim = new LazyPrimMST();
        prim.setGraph(graph);
        prim.setInitialVertex(0);
        prim.runPrim();
        System.out.println(prim.completeTree());
        System.out.println(prim.edges());
        System.out.println(prim.getMaxWeight());
    }

    @DisplayName("Edge Case Prim")
    @Test
    public void testTwo() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
        DirectedEdge e1 = new DirectedEdge(0, 1, 4);
        graph.addEdge(e1);
        DirectedEdge e2 = new DirectedEdge(0, 2, 2);
        graph.addEdge(e2);
        DirectedEdge e3 = new DirectedEdge(1, 2, 1);
        graph.addEdge(e3);
        LazyPrimMST prim = new LazyPrimMST();
        prim.setGraph(graph);
        prim.setInitialVertex(0);
        prim.runPrim();
        System.out.println(prim.completeTree());
        System.out.println(prim.getMaxWeight());
        System.out.println(prim.edges());
    }

    @DisplayName("Graph Cannot Form Tree From Start Vertex")
    @Test
    public void testThree() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
        DirectedEdge e1 = new DirectedEdge(0, 1, 4);
        graph.addEdge(e1);
        DirectedEdge e2 = new DirectedEdge(2, 1, 2);
        graph.addEdge(e2);
        LazyPrimMST prim = new LazyPrimMST();
        prim.setGraph(graph);
        prim.setInitialVertex(0);
        prim.runPrim();
        System.out.println(prim.completeTree());
        System.out.println(prim.edges());
        System.out.println(prim.weight());
    }

    @DisplayName("Graph That Has Multiple Trees")
    @Test
    public void testFour() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
        DirectedEdge e1 = new DirectedEdge(0, 1, 4);
        graph.addEdge(e1);
        DirectedEdge e2 = new DirectedEdge(2, 3, 2);
        graph.addEdge(e2);
        LazyPrimMST prim = new LazyPrimMST();
        prim.setGraph(graph);
        prim.setInitialVertex(0);
        prim.runPrim();
        System.out.println(prim.completeTree());
        System.out.println(prim.edges());
        System.out.println(prim.weight());
    }

    @DisplayName("Test Prim With Cycle")
    @Test
    public void testFive() {
        DynamicVertexEdgeWeightedDigraph graph = new DynamicVertexEdgeWeightedDigraph();
        DirectedEdge e1 = new DirectedEdge(0, 1, 3);
        graph.addEdge(e1);
        DirectedEdge e2 = new DirectedEdge(1, 2, 5);
        graph.addEdge(e2);
        DirectedEdge e3 = new DirectedEdge(2, 1, 1);
        graph.addEdge(e3);
        DirectedEdge e4 = new DirectedEdge(2, 3, 100);
        graph.addEdge(e4);
        DirectedEdge e5 = new DirectedEdge(3, 4, 3);
        graph.addEdge(e5);
        DirectedEdge e6 = new DirectedEdge(4, 5, 4);
        graph.addEdge(e6);
        DirectedEdge e7 = new DirectedEdge(5, 3, 2);
        graph.addEdge(e7);
        LazyPrimMST prim = new LazyPrimMST();
        prim.setGraph(graph);
        prim.setInitialVertex(0);
        prim.runPrim();
        System.out.println(prim.completeTree());
        System.out.println(prim.getMaxWeight());
        System.out.println(prim.edges());
    }
}
