package edu.yu.da;

import java.util.*;

public class ThereAndBackAgain extends ThereAndBackAgainBase {

    int V;
    Map<String, Integer> vertices;
    Map<Integer, String> verticesReversed;
    DynamicVertexEdgeWeightedDigraph graph;
    String startVertex;
    boolean theDeedHasBeenDone;
    boolean[] candidatesTested;
    boolean candidateFound;
    String goalVertex;
    Double goalCost;
    LinkedList<String> firstPath;
    LinkedList<String> secondPath;

    public ThereAndBackAgain(String startVertex) {
        super(startVertex);
        if (startVertex == null || startVertex.length() < 1) {
            throw new IllegalArgumentException("Start Vertex Length is Less Than One");
        }
        this.graph = new DynamicVertexEdgeWeightedDigraph();
        this.vertices = new HashMap<>();
        this.verticesReversed = new HashMap<>();
        this.V = 0;
        this.startVertex = startVertex;
        this.theDeedHasBeenDone = false;
        this.goalVertex = null;
        this.goalCost = 0.0;
    }

    @Override
    public void addEdge(String v, String w, double weight) {
        if (w == null || v == null || v.length() < 1 || w.length() < 1) {
            throw new IllegalArgumentException("Can't add String vertex with length less than one");
        }
        if (v.equals(w)) {
            throw new IllegalArgumentException("Can't add an edge to the same vertex");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Can't add a negative weight edge");
        }
        if (this.theDeedHasBeenDone) {
            throw new IllegalStateException("doIt() has already been invoked");
        }
        int vertexV;
        int vertexW;

        //Find vertex V
        if (!this.vertices.containsKey(v)) {
            vertexV = V++;
            this.vertices.put(v, vertexV);
            this.verticesReversed.put(vertexV, v);
        } else {
            vertexV = this.vertices.get(v);
        }

        //Find vertex W
        if (!this.vertices.containsKey(w)) {
            vertexW = V++;
            this.vertices.put(w, vertexW);
            this.verticesReversed.put(vertexW, w);
        } else {
            vertexW = this.vertices.get(w);
        }

        //Check if there already exists an edge between these two vertices
        if (this.graph.adj(vertexV) != null) {
            for (DirectedEdge e: this.graph.adj(vertexV)) {
                if (e.to() == vertexW) {
                    throw new IllegalArgumentException("There already exists an edge between these two vertices");
                }
            }
        }

        DirectedEdge edge = new DirectedEdge(vertexV, vertexW, weight);
        DirectedEdge edgeBack = new DirectedEdge(vertexW, vertexV, weight);
        this.graph.addEdge(edge);
        this.graph.addEdge(edgeBack);
    }

    @Override
    public void doIt() {
        if(this.theDeedHasBeenDone) {
            throw new IllegalStateException("You can't doIt() twice!");
        }
        this.theDeedHasBeenDone = true;
        this.candidatesTested = new boolean[this.V];
        if (!this.vertices.containsKey(this.startVertex)) {
            return;
        }
        Dijkstra dijkstra = new Dijkstra(this.graph, this.vertices.get(this.startVertex));
        IndexMaxPQ<Double> maxPQ = dijkstra.maxPQ();
        while (!maxPQ.isEmpty() && !candidateFound) {
            int i = maxPQ.delMax();
            //Check if this node is still in contention
            if (this.candidatesTested[i]) {
                continue;
            }
            //Traverse back to the start index from i if it is still in contention
            this.candidatesTested[i] = true;
            LinkedList<String> path = new LinkedList<>();
            path.addFirst(this.verticesReversed.get(i));
            for (List<DirectedEdge> list = dijkstra.edgeTo.get(i); list.size() != 0;) {
                //If there's a vertex along that route with multiple shortest paths, we've found a solution
                //To find both paths, take each path along its route and ignore any future split routes
                if (list.size() > 1 && !this.candidateFound) {
                    this.candidateFound = true;
                    this.goalVertex = this.verticesReversed.get(i);
                    this.goalCost = dijkstra.distTo(i);
                    LinkedList<String> path2 = new LinkedList<>(path);
                    DirectedEdge e2 = list.get(1);
                    path2.addFirst(this.verticesReversed.get(e2.from()));
                    List<DirectedEdge> path2List = dijkstra.edgeTo.get(e2.from());
                    secondPath(dijkstra, path2, path2List);
                }
                //If not, eliminate every vertex along that route from contention and continue along
                DirectedEdge e = list.get(0);
                this.candidatesTested[e.from()] = true;
                path.addFirst(this.verticesReversed.get(e.from()));
                list = dijkstra.edgeTo.get(e.from());
            }
            if (this.candidateFound) {
                this.firstPath = path;
            }
        }
    }

    public void secondPath(Dijkstra d, LinkedList<String> path, List<DirectedEdge> vertex) {
        for (List<DirectedEdge> list = vertex; list.size() != 0;) {
            DirectedEdge e = list.get(0);
            path.addFirst(this.verticesReversed.get(e.from()));
            list = d.edgeTo.get(e.from());
        }
        this.secondPath = path;
    }

    @Override
    public String goalVertex() {
        if (!this.theDeedHasBeenDone) {
            throw new IllegalStateException("doIt() has not yet been invoked");
        }
        return this.goalVertex;
    }

    @Override
    public double goalCost() {
        if (!this.theDeedHasBeenDone) {
            throw new IllegalStateException("doIt() has not yet been invoked");
        }
        return this.goalCost;
    }

    @Override
    public List<String> getOneLongestPath() {
        if (!this.theDeedHasBeenDone) {
            throw new IllegalStateException("doIt() has not yet been invoked");
        }
        if (!this.candidateFound) {
            return Collections.EMPTY_LIST;
        }
        List<String> firstPath = (List<String>) this.firstPath;
        List<String> secondPath = (List<String>) this.secondPath;
        if (firstPath.hashCode() < secondPath.hashCode()) {
            return firstPath;
        }
        else {
            return secondPath;
        }
    }

    @Override
    public List<String> getOtherLongestPath() {
        if (!this.theDeedHasBeenDone) {
            throw new IllegalStateException("doIt() has not yet been invoked");
        }
        if (!this.candidateFound) {
            return Collections.EMPTY_LIST;
        }
        List<String> firstPath = (List<String>) this.firstPath;
        List<String> secondPath = (List<String>) this.secondPath;
        if (firstPath.hashCode() > secondPath.hashCode()) {
            return firstPath;
        }
        else {
            return secondPath;
        }
    }
}