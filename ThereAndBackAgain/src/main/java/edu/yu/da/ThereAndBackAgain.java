package edu.yu.da;

import java.util.*;

public class ThereAndBackAgain extends ThereAndBackAgainBase {

    int V;
    Map<String, Integer> vertices;
    DynamicVertexEdgeWeightedDigraph graph;
    String startVertex;
    boolean theDeedHasBeenDone;
    boolean[] candidatesTested;

    public ThereAndBackAgain(String startVertex) {
        super(startVertex);
        if (startVertex.length() < 1) {
            throw new IllegalArgumentException("Start Vertex Length is Less Than One");
        }
        this.graph = new DynamicVertexEdgeWeightedDigraph();
        this.vertices = new HashMap<>();
        this.V = 0;
        this.startVertex = startVertex;
        this.theDeedHasBeenDone = false;
    }

    @Override
    public void addEdge(String v, String w, double weight) {
        if (v.equals(w)) {
            throw new IllegalArgumentException("Can't add an edge to the same vertex");
        }
        if (v.length() < 1 || w.length() < 1) {
            throw new IllegalArgumentException("Can't add String vertex with length less than one");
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
        } else {
            vertexV = this.vertices.get(v);
        }

        //Find vertex W
        if (!this.vertices.containsKey(w)) {
            vertexW = V++;
            this.vertices.put(w, vertexW);
        } else {
            vertexW = this.vertices.get(w);
        }

        //Check if there already exists an edge between these two vertices
        for (DirectedEdge e: this.graph.adj(vertexV)) {
            if (e.to() == vertexW) {
                throw new IllegalArgumentException("There already exists an edge between these two vertices");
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
        Dijkstra dijkstra = new Dijkstra(this.graph, this.vertices.get(this.startVertex));
        IndexMaxPQ<Double> maxPQ = dijkstra.maxPQ();
        while (!maxPQ.isEmpty()) {
            int i = maxPQ.delMax();
            //Traverse back to S from i
            //If there's a vertex along that route with multiple shortest paths, that's it
                //To find both paths, take each path along its route and ignore any future split routes
            //If not, eliminate every vertex along that route from contention
            if (dijkstra.hasPathTo(i)) {

            }
        }
    }

    @Override
    public String goalVertex() {
        return null;
    }

    @Override
    public double goalCost() {
        return 0;
    }

    @Override
    public List<String> getOneLongestPath() {
        return null;
    }

    @Override
    public List<String> getOtherLongestPath() {
        return null;
    }
}