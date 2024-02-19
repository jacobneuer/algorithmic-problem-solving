package edu.yu.da;

import java.util.*;

//Source for much of the code: https://algs4.cs.princeton.edu/43mst/LazyPrimMST.java.html

public class LazyPrimMST {
    private static final double FLOATING_POINT_EPSILON = 1.0E-12;

    private DynamicVertexEdgeWeightedDigraph graph;
    private double weight;       // total weight of MST
    private ArrayDeque<DirectedEdge> mst;     // edges in the MST
    private boolean[] marked;    // marked[v] = true iff v on tree
    private MinPQ<DirectedEdge> pq;      // edges with one endpoint in tree
    private double maxWeight;
    private int verticesReached;
    private int initialVertex;
    private int secondVertex;

    public LazyPrimMST() {
        maxWeight = -1.0;
        verticesReached = 0;
        mst = new ArrayDeque<>();
        pq = new MinPQ<>();
        initialVertex = -1;
        secondVertex = -1;

        // check optimality conditions
        //assert check(G);
    }

    public void setGraph (DynamicVertexEdgeWeightedDigraph G) {
        graph = G;
        marked = new boolean[G.V()];
    }

    public void setInitialVertex(int index) {
        this.initialVertex = index;
    }

    public void setSecondVertex(int index) {
        this.secondVertex = index;
    }

    public void runPrim() {
        prim(graph, initialVertex);
    }

    // run Prim's algorithm
    private void prim(DynamicVertexEdgeWeightedDigraph G, int s) {
        verticesReached = 0;
        maxWeight = 0;
        mst.clear();
        if (s != -1) {
            scan(G, s);
            verticesReached++;
        }
        if (secondVertex != -1) {
            scan(G, secondVertex);
            verticesReached++;
        }
        while (!pq.isEmpty()) {                        // better to stop when mst has V-1 edges
            DirectedEdge e = pq.delMin();                      // smallest edge on pq
            int v = e.from(), w = e.to();        // two endpoints
            assert marked[v] || marked[w];
            if (marked[v] && marked[w]) continue;      // lazy, both v and w already scanned
            mst.addLast(e);                            // add e to MST
            if (e.weight() > maxWeight) {
                maxWeight = e.weight();
            }
            verticesReached++;
            weight += e.weight();
            if (!marked[v]) scan(G, v);               // v becomes part of tree
            if (!marked[w]) scan(G, w);               // w becomes part of tree
        }
    }

    // add all edges e incident to v onto pq if the to endpoint has not yet been scanned
    private void scan(DynamicVertexEdgeWeightedDigraph G, int v) {
        assert !marked[v];
        marked[v] = true;
        for (DirectedEdge e : G.adj(v))
            if (!marked[e.to()]) pq.insert(e);
    }

    /**
     * Returns the edges in a minimum spanning tree (or forest).
     * @return the edges in a minimum spanning tree (or forest) as
     *    an iterable of edges
     */
    public Iterable<DirectedEdge> edges() {
        return mst;
    }

    public boolean completeTree() {
        return graph.V() == verticesReached;
    }

    public double getMaxWeight() {
        return maxWeight;
    }

    /**
     * Returns the sum of the edge weights in a minimum spanning tree (or forest).
     * @return the sum of the edge weights in a minimum spanning tree (or forest)
     */
    public double weight() {
        return weight;
    }

    // check optimality conditions (takes time proportional to E V lg* V)
    private boolean check(DynamicVertexEdgeWeightedDigraph G) {

        // check weight
        double totalWeight = 0.0;
        for (DirectedEdge e : edges()) {
            totalWeight += e.weight();
        }
        if (Math.abs(totalWeight - weight()) > FLOATING_POINT_EPSILON) {
            System.err.printf("Weight of edges does not equal weight(): %f vs. %f\n", totalWeight, weight());
            return false;
        }

        // check that it is acyclic
        UF uf = new UF(G.V());
        for (DirectedEdge e : edges()) {
            int v = e.from(), w = e.to();
            if (uf.find(v) == uf.find(w)) {
                System.err.println("Not a forest");
                return false;
            }
            uf.union(v, w);
        }

        // check that it is a spanning forest
        for (DirectedEdge e : G.edges()) {
            int v = e.from(), w = e.to();
            if (uf.find(v) != uf.find(w)) {
                System.err.println("Not a spanning forest");
                return false;
            }
        }

        // check that it is a minimal spanning forest (cut optimality conditions)
        for (DirectedEdge e : edges()) {

            // all edges in MST except e
            uf = new UF(G.V());
            for (DirectedEdge f : mst) {
                int x = f.from(), y = f.to();
                if (f != e) uf.union(x, y);
            }

            // check that e is min weight edge in crossing cut
            for (DirectedEdge f : G.edges()) {
                int x = f.from(), y = f.to();
                if (uf.find(x) != uf.find(y)) {
                    if (f.weight() < e.weight()) {
                        System.err.println("DirectedEdge " + f + " violates cut optimality conditions");
                        return false;
                    }
                }
            }

        }

        return true;
    }

}