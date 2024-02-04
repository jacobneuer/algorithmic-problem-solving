package edu.yu.da;

import java.util.*;
//Source for the majority of the code: https://algs4.cs.princeton.edu/44sp/DijkstraSP.java.html
public class Dijkstra {
    private double[] distTo;
    public Map<Integer, List<DirectedEdge>> edgeTo;
    private IndexMinPQ<Double> pq;
    private IndexMaxPQ<Double> maxPQ;

    public Dijkstra(DynamicVertexEdgeWeightedDigraph G, int s) {
        for (DirectedEdge e : G.edges()) {
            if (e.weight() < 0)
                throw new IllegalArgumentException("edge " + e + " has negative weight");
        }

        distTo = new double[G.V()];
        edgeTo = new HashMap<>();

        validateVertex(s);

        for (int v = 0; v < G.V(); v++) {
            distTo[v] = Double.POSITIVE_INFINITY;
            edgeTo.put(v, new ArrayList<DirectedEdge>());
        }
        distTo[s] = 0.0;

        maxPQ = new IndexMaxPQ<Double>(G.V());

        // relax vertices in order of distance from s
        pq = new IndexMinPQ<Double>(G.V());
        pq.insert(s, distTo[s]);
        while (!pq.isEmpty()) {
            int v = pq.delMin();
            for (DirectedEdge e : G.adj(v))
                relax(e);
        }

        // check optimality conditions
        assert check(G, s);
    }

    // relax edge e and update pq if changed
    private void relax(DirectedEdge e) {
        int v = e.from(), w = e.to();
        if (distTo[w] > distTo[v] + e.weight()) {
            distTo[w] = distTo[v] + e.weight();
            edgeTo.get(w).clear();
            edgeTo.get(w).add(e);
            if (pq.contains(w)) {
                pq.decreaseKey(w, distTo[w]);
            } else {
                pq.insert(w, distTo[w]);
            }
            if (maxPQ.contains(w)) {
                maxPQ.decreaseKey(w, distTo[w]);
            } else {
                maxPQ.insert(w, distTo[w]);
            }
        }
        else if (distTo[w] == distTo[v] + e.weight()) {
            distTo[w] = distTo[v] + e.weight();
            edgeTo.get(w).add(e);
            if (!pq.contains(w)) {
                pq.insert(w, distTo[w]);
            }
            if (!maxPQ.contains(w)) {
                maxPQ.insert(w, distTo[w]);
            }
        }
    }

    public double distTo(int v) {
        validateVertex(v);
        return distTo[v];
    }

    public boolean hasPathTo(int v) {
        validateVertex(v);
        return distTo[v] < Double.POSITIVE_INFINITY;
    }

    public Iterable<DirectedEdge> pathTo(int v) {
        validateVertex(v);
        if (!hasPathTo(v)) return null;
        Stack<DirectedEdge> path = new Stack<DirectedEdge>();
        if (edgeTo.get(v).size() == 0) {
            return null;
        }
        for (List<DirectedEdge> list = edgeTo.get(v); list.size() != 0;) {
            DirectedEdge e = list.get(0);
            path.push(e);
            list = edgeTo.get(e.from());
        }
        return path;
    }

    public IndexMaxPQ<Double> maxPQ() {
        return this.maxPQ;
    }


    // check optimality conditions:
    // (i) for all edges e:            distTo[e.to()] <= distTo[e.from()] + e.weight()
    // (ii) for all edge e on the SPT: distTo[e.to()] == distTo[e.from()] + e.weight()
    private boolean check(DynamicVertexEdgeWeightedDigraph G, int s) {

        // check that edge weights are non-negative
        for (DirectedEdge e : G.edges()) {
            if (e.weight() < 0) {
                System.err.println("negative edge weight detected");
                return false;
            }
        }

        // check that distTo[v] and edgeTo[v] are consistent
        if (distTo[s] != 0.0 || edgeTo.get(s).size() != 0) {
            System.err.println("distTo[s] and edgeTo[s] inconsistent");
            return false;
        }
        for (int v = 0; v < G.V(); v++) {
            if (v == s) continue;
            if (edgeTo.get(v).size() == 0 && distTo[v] != Double.POSITIVE_INFINITY) {
                System.err.println("distTo[] and edgeTo[] inconsistent");
                return false;
            }
        }

        // check that all edges e = v->w satisfy distTo[w] <= distTo[v] + e.weight()
        for (int v = 0; v < G.V(); v++) {
            for (DirectedEdge e : G.adj(v)) {
                int w = e.to();
                if (distTo[v] + e.weight() < distTo[w]) {
                    System.err.println("edge " + e + " not relaxed");
                    return false;
                }
            }
        }

        // check that all edges e = v->w on SPT satisfy distTo[w] == distTo[v] + e.weight()
        for (int w = 0; w < G.V(); w++) {
            if (edgeTo.get(w).size() == 0) continue;
            DirectedEdge e = edgeTo.get(w).get(0);
            int v = e.from();
            if (w != e.to()) return false;
            if (distTo[v] + e.weight() != distTo[w]) {
                System.err.println("edge " + e + " on shortest path not tight");
                return false;
            }
        }
        return true;
    }

    // throw an IllegalArgumentException unless {@code 0 <= v < V}
    private void validateVertex(int v) {
        int V = distTo.length;
        if (v < 0 || v >= V)
            throw new IllegalArgumentException("vertex " + v + " is not between 0 and " + (V-1));
    }

}