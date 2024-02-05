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

    @DisplayName("Testing graph API")
    @Test
    void testGraphApi(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        // Need to fix the pathTo method to work for the edgeTo array to a list of edgesTo
        testThereAndBackAgain.addEdge("Zero", "One", 2);
        testThereAndBackAgain.addEdge("One", "Two", 1);
        testThereAndBackAgain.addEdge("Two", "Three", 2);
        testThereAndBackAgain.addEdge("One", "Four", 3);
        testThereAndBackAgain.addEdge("Three", "Five", 5); // When I take this edge out, there is still a shortest longestPath via 8, but the goal cost lechora is too long, figure out why
        testThereAndBackAgain.addEdge("Four", "Five", 5);
        testThereAndBackAgain.addEdge("Four", "Six", 10);
        testThereAndBackAgain.addEdge("Five", "Six", 1);
        testThereAndBackAgain.addEdge("Six", "Seven", 3);
        testThereAndBackAgain.addEdge("Ten", "Eleven", 100);
        testThereAndBackAgain.addEdge("Ten", "Zero", 100);
        testThereAndBackAgain.addEdge("Zero", "Eight", 1);
        testThereAndBackAgain.addEdge("Eight", "One", 1);



        testThereAndBackAgain.doIt();

        // Need to validate if invalid startVertex is given
        // Test that even if there are multiple shortest paths, only 2 edges get added to the edgeTo list for given vertex
        // I tested this with printlns and lechora it works
        // Test that on computerShortestLongestPath if traversal is currently on a split, it won't split again should it encounter one
        // I tested this with printlns and lechora it works
    }

    @DisplayName("Test getter properties after executing ThereAndBackAgain")
    @Test
    void testThereAndBackAgain_01() {
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 2);
        testThereAndBackAgain.addEdge("One", "Two", 1);
        testThereAndBackAgain.addEdge("Two", "Three", 2);
        testThereAndBackAgain.addEdge("One", "Four", 3);
        testThereAndBackAgain.addEdge("Three", "Five", 5);
        testThereAndBackAgain.addEdge("Four", "Five", 5);
        testThereAndBackAgain.addEdge("Four", "Six", 10);
        testThereAndBackAgain.addEdge("Five", "Six", 1);
        testThereAndBackAgain.addEdge("Six", "Seven", 3);

        testThereAndBackAgain.doIt();

        assertAll("Various properties after executing ThereAndBackAgain",
                () -> assertEquals("Seven", testThereAndBackAgain.goalVertex()),
                () -> assertEquals(14.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = new ArrayList<>(Arrays.asList("Zero", "One", "Four", "Five", "Six", "Seven"));
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = new ArrayList<>(Arrays.asList("Zero", "One", "Two", "Three", "Five", "Six", "Seven"));
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Test addEdge throws exception for duplicate edge")
    @Test
    void addDuplicateEdge_01(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 2);

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Zero", "One", 1);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for duplicate edge")
    @Test
    void addDuplicateEdge_02(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("One", "Zero", 2);

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Zero", "One", 1);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for duplicate edge")
    @Test
    void addDuplicateEdge_03(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 2);

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Zero", "One", 2);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for weight below 0")
    @Test
    void addDuplicateEdge_04(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Zero", "One", 0);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for String less than 0")
    @Test
    void addDuplicateEdge_05(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Zero", "", 5);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for String less than 0")
    @Test
    void addDuplicateEdge_06(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");

        assertThrows(IllegalArgumentException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("", "One", 0);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test addEdge throws exception for doIt already invoked")
    @Test
    void addDuplicateEdge_07(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 5);
        testThereAndBackAgain.doIt();

        assertThrows(IllegalStateException.class, () -> {
            // Call the method that should throw the exception
            testThereAndBackAgain.addEdge("Five", "Seven", 3);  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test that the goal vertex method throws IAG bc doIt not yet invoked")
    @Test
    void goalVertexIAG(){
        assertThrows(IllegalArgumentException.class, () -> {
            ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
            // Call the method that should throw the exception
            testThereAndBackAgain.goalVertex();  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test that the goalCost method throws IAG bc doIt not yet invoked")
    @Test
    void goalCostIAG(){
        assertThrows(IllegalArgumentException.class, () -> {
            ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
            // Call the method that should throw the exception
            testThereAndBackAgain.goalCost();  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test that the getOneLongestPath method throws IAG bc doIt not yet invoked")
    @Test
    void getOneLongestPathIAG(){
        assertThrows(IllegalArgumentException.class, () -> {
            ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
            // Call the method that should throw the exception
            testThereAndBackAgain.getOneLongestPath();  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test that the getOtherLongestPath method throws IAG bc doIt not yet invoked")
    @Test
    void getOtherLongestPathIAG(){
        assertThrows(IllegalArgumentException.class, () -> {
            ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
            // Call the method that should throw the exception
            testThereAndBackAgain.getOtherLongestPath();  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test that the doIt method throws IAG bc doIt already invoked")
    @Test
    void doItIAG(){

        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 5);
        testThereAndBackAgain.addEdge("One", "Two", 5);
        testThereAndBackAgain.addEdge("Two", "Eight",  2.5);
        testThereAndBackAgain.addEdge("Eight", "Three", 2.5);
        testThereAndBackAgain.addEdge("Two", "Three", 5);
        testThereAndBackAgain.addEdge("Three", "Four", 5);
        testThereAndBackAgain.addEdge("Five", "Six", 5);
        testThereAndBackAgain.doIt();
        assertThrows(IllegalStateException.class, () -> {

            // Call the method that should throw the exception
            testThereAndBackAgain.doIt();  // Assuming the third parameter is the weight
        });
    }

    @DisplayName("Test no valid path returns correct results")
    @Test
    void testNoValidPath_01(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        // Need to fix the pathTo method to work for the edgeTo array to a list of edgesTo
        testThereAndBackAgain.addEdge("Zero", "One", 2);
        testThereAndBackAgain.addEdge("One", "Two", 1);
        testThereAndBackAgain.addEdge("Two", "Three", 2);
        testThereAndBackAgain.addEdge("One", "Four", 3);
        testThereAndBackAgain.addEdge("Three", "Five", 5); // When I take this edge out, there is still a shortest longestPath via 8, but the goal cost lechora is too long, figure out why



        testThereAndBackAgain.doIt();

        assertAll("Various properties return correctly after executing ThereAndBackAgain with no valid solution",
                () -> assertNull(testThereAndBackAgain.goalVertex()),
                () -> assertEquals(0.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = Collections.EMPTY_LIST;
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = Collections.EMPTY_LIST;
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Test no valid path because addEdge was never called when doIt was called returns correct results")
    @Test
    void testNoValidPath_02(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Five");
        testThereAndBackAgain.addEdge("Zero", "One", 2);
        testThereAndBackAgain.addEdge("One", "Two", 1);
        testThereAndBackAgain.addEdge("Two", "Three", 2);

        testThereAndBackAgain.doIt();

        assertAll("Various properties return correctly after executing ThereAndBackAgain with no valid solution",
                () -> assertNull(testThereAndBackAgain.goalVertex()),
                () -> assertEquals(0.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = Collections.EMPTY_LIST;
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = Collections.EMPTY_LIST;
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Test no valid path because startVertex was never added via addEdge when doIt was called returns correct results")
    @Test
    void testNoValidPath_03(){
        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.doIt();

        assertAll("Various properties return correctly after executing ThereAndBackAgain with no valid solution",
                () -> assertNull(testThereAndBackAgain.goalVertex()),
                () -> assertEquals(0.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = Collections.EMPTY_LIST;
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = Collections.EMPTY_LIST;
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Test that the doIt method returns correct results")
    @Test
    void doItCorrectResults_01(){

        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("Zero");
        testThereAndBackAgain.addEdge("Zero", "One", 5);
        testThereAndBackAgain.addEdge("One", "Two", 5);
        testThereAndBackAgain.addEdge("Two", "Eight",  2.5);
        testThereAndBackAgain.addEdge("Eight", "Three", 2.5);
        testThereAndBackAgain.addEdge("Two", "Three", 5);
        testThereAndBackAgain.addEdge("Three", "Four", 5);
        testThereAndBackAgain.doIt();

        assertAll("Various properties after executing ThereAndBackAgain",
                () -> assertEquals("Four", testThereAndBackAgain.goalVertex()),
                () -> assertEquals(20.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = new ArrayList<>(Arrays.asList("Zero", "One", "Two", "Eight", "Three", "Four"));
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = new ArrayList<>(Arrays.asList("Zero", "One", "Two", "Three", "Four"));
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Test that the doIt method returns correct results")
    @Test
    void doItCorrectResults_02(){

        ThereAndBackAgain testThereAndBackAgain = new ThereAndBackAgain("One");
        testThereAndBackAgain.addEdge("One", "Two", 5);
        testThereAndBackAgain.addEdge("Two", "Four", 4);
        testThereAndBackAgain.addEdge("Four", "Six",  3);
        testThereAndBackAgain.addEdge("Four", "Seven", 2);
        testThereAndBackAgain.addEdge("One", "Three", 5);
        testThereAndBackAgain.addEdge("Three", "Five", 4);
        testThereAndBackAgain.addEdge("Five", "Seven", 2);
        testThereAndBackAgain.addEdge("Seven", "Eight", 1);
        testThereAndBackAgain.doIt();

        assertAll("Various properties after executing ThereAndBackAgain",
                () -> assertEquals("Eight", testThereAndBackAgain.goalVertex()),
                () -> assertEquals(12.0, testThereAndBackAgain.goalCost()),
                () -> {
                    List<String> shorterPathResult = testThereAndBackAgain.getOneLongestPath();
                    List<String> correctShorterPath = new ArrayList<>(Arrays.asList("One", "Three", "Five", "Seven", "Eight"));
                    assertEquals(correctShorterPath, shorterPathResult);
                },
                () -> {
                    List<String> longerPathResult = testThereAndBackAgain.getOtherLongestPath();
                    List<String> correctLongerPath = new ArrayList<>(Arrays.asList("One", "Two", "Four", "Seven", "Eight"));
                    assertEquals(correctLongerPath, longerPathResult);
                }
        );
    }

    @DisplayName("Professor's test")
    @Test
    void doItCorrectResults_03() {
        final String startVertex = "a";
        final ThereAndBackAgainBase taba = new ThereAndBackAgain(startVertex);
        taba.addEdge(startVertex, "b", 1.0);
        taba.addEdge("b", "c", 2.0);
        taba.doIt();

        assertAll("Various properties after executing ThereAndBackAgain",
                () -> assertNull(taba.goalVertex(), "goalVertex"),
                () -> assertEquals(0.0, taba.goalCost(), "goalCost"),
                () -> assertEquals(Collections.emptyList(), taba.getOneLongestPath(), "getOneLongestPath"),
                () -> assertEquals(Collections.emptyList(), taba.getOtherLongestPath(), "getOtherLongestPath")
        );
    }

}
