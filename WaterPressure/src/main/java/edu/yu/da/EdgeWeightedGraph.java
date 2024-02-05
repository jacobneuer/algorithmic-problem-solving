package edu.yu.da;

import java.util.*;
//Source: https://algs4.cs.princeton.edu/43mst/EdgeWeightedGraph.java.html
public class EdgeWeightedGraph {
    private static final String NEWLINE = System.getProperty("line.separator");

    private int E;
    private Map<Integer, ArrayList<Edge>> adj;

    public EdgeWeightedGraph() {
        this.E = 0;
        adj = new HashMap<Integer, ArrayList<Edge>>();
    }

    /**
     * Returns the number of vertices in this edge-weighted graph.
     *
     * @return the number of vertices in this edge-weighted graph
     */
    public int V() {
        return adj.keySet().size();
    }

    /**
     * Returns the number of edges in this edge-weighted graph.
     *
     * @return the number of edges in this edge-weighted graph
     */
    public int E() {
        return E;
    }

    /**
     * Adds the undirected edge {@code e} to this edge-weighted graph.
     *
     * @param  e the edge
     * @throws IllegalArgumentException unless both endpoints are between {@code 0} and {@code V-1}
     */
    public void addEdge(Edge e) {
        int v = e.either();
        int w = e.other(v);
        //Add to adj list of v
        if (adj.containsKey(v)) {
            ArrayList<Edge> list = adj.get(v);
            list.add(e);
        }
        else {
            ArrayList<Edge> list = new ArrayList<>();
            list.add(e);
            adj.put(v, list);
        }
        //Add to adj list of w
        if (adj.containsKey(w)) {
            ArrayList<Edge> list = adj.get(w);
            list.add(e);
        }
        else {
            ArrayList<Edge> list = new ArrayList<>();
            list.add(e);
            adj.put(w, list);
        }
        E++;
    }

    /**
     * Returns the edges incident on vertex {@code v}.
     *
     * @param  v the vertex
     * @return the edges incident on vertex {@code v} as an Iterable
     * @throws IllegalArgumentException unless {@code 0 <= v < V}
     */
    public Iterable<Edge> adj(int v) {
        return adj.get(v);
    }

    /**
     * Returns the degree of vertex {@code v}.
     *
     * @param  v the vertex
     * @return the degree of vertex {@code v}
     * @throws IllegalArgumentException unless {@code 0 <= v < V}
     */
    public int degree(int v) {
        if (adj.containsKey(v)) {
            return adj.get(v).size();
        }
        else {
            return 0;
        }
    }

    /**
     * Returns all edges in this edge-weighted graph.
     * To iterate over the edges in this edge-weighted graph, use foreach notation:
     * {@code for (Edge e : G.edges())}.
     *
     * @return all edges in this edge-weighted graph, as an iterable
     */
    public Iterable<Edge> edges() {
        List<Edge> list = new ArrayList<Edge>();
        for (int v = 0; v < V(); v++) {
            int selfLoops = 0;
            for (Edge e : adj(v)) {
                if (e.other(v) > v) {
                    list.add(e);
                }
                // add only one copy of each self loop (self loops will be consecutive)
                else if (e.other(v) == v) {
                    if (selfLoops % 2 == 0) list.add(e);
                    selfLoops++;
                }
            }
        }
        return list;
    }

    /**
     * Returns a string representation of the edge-weighted graph.
     * This method takes time proportional to <em>E</em> + <em>V</em>.
     *
     * @return the number of vertices <em>V</em>, followed by the number of edges <em>E</em>,
     *         followed by the <em>V</em> adjacency lists of edges
     */
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(V() + " " + E + NEWLINE);
        for (Map.Entry<Integer, ArrayList<Edge>> entry: adj.entrySet()) {
            s.append(entry.getKey() + ": ");
            for (Edge e : entry.getValue()) {
                s.append(e + "  ");
            }
            s.append(NEWLINE);
        }
        return s.toString();
    }

}
