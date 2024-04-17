package edu.yu.da;

import java.util.*;

//Most code is from the following source: https://algs4.cs.princeton.edu/64maxflow/FlowNetwork.java.html

public class FlowNetwork {
    private static final String NEWLINE = System.getProperty("line.separator");

    private int E;
    private Map<Integer, ArrayList<FlowEdge>> adj;

    /**
     * Initializes an empty flow network with {@code V} vertices and 0 edges.
     * @throws IllegalArgumentException if {@code V < 0}
     */
    public FlowNetwork() {
        this.E = 0;
        adj = new HashMap<>();
    }

    /**
     * Returns the number of vertices in the edge-weighted graph.
     * @return the number of vertices in the edge-weighted graph
     */
    public int V() {
        return adj.keySet().size();
    }

    /**
     * Returns the number of edges in the edge-weighted graph.
     * @return the number of edges in the edge-weighted graph
     */
    public int E() {
        return E;
    }

    /**
     * Adds the edge {@code e} to the network.
     * @param e the edge
     * @throws IllegalArgumentException unless endpoints of edge are between
     *         {@code 0} and {@code V-1}
     */
    public void addEdge(FlowEdge e) {
        int v = e.from();
        int w = e.to();
        //Add e to v's edges to
        if (adj.containsKey(v)) {
            ArrayList<FlowEdge> list = adj.get(v);
            list.add(e);
        }
        else {
            ArrayList<FlowEdge> list = new ArrayList<>();
            list.add(e);
            adj.put(v, list);
        }
        //If w was not added yet to the graph, add it
        if (adj.containsKey(w)) {
            ArrayList<FlowEdge> list = adj.get(w);
            list.add(e);
        }
        else {
            ArrayList<FlowEdge> list = new ArrayList<>();
            list.add(e);
            adj.put(w, list);
        }
        E++;
    }

    /**
     * Returns the edges incident on vertex {@code v} (includes both edges pointing to
     * and from {@code v}).
     * @param v the vertex
     * @return the edges incident on vertex {@code v} as an Iterable
     * @throws IllegalArgumentException unless {@code 0 <= v < V}
     */
    public Iterable<FlowEdge> adj(int v) {
        if (adj.get(v) != null) {
            return adj.get(v);
        }
        return new ArrayList<>();
    }

    // return list of all edges - excludes self loops
    public Iterable<FlowEdge> edges() {
        Bag<FlowEdge> list = new Bag<>();
        for (int v = 0; v < V(); v++)
            for (FlowEdge e : adj(v)) {
                if (e.to() != v)
                    list.add(e);
            }
        return list;
    }


    /**
     * Returns a string representation of the flow network.
     * This method takes time proportional to <em>E</em> + <em>V</em>.
     * @return the number of vertices <em>V</em>, followed by the number of edges <em>E</em>,
     *    followed by the <em>V</em> adjacency lists
     */
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(V() + " " + E + NEWLINE);
        for (int v = 0; v < V(); v++) {
            s.append(v + ":  ");
            for (FlowEdge e : adj(v)) {
                if (e.to() != v) s.append(e + "  ");
            }
            s.append(NEWLINE);
        }
        return s.toString();
    }

}
