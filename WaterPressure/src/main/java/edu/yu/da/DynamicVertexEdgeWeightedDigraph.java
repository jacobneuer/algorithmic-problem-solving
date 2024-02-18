package edu.yu.da;

import java.util.*;
//Source of much of the code: https://algs4.cs.princeton.edu/44sp/EdgeWeightedDigraph.java.html
public class DynamicVertexEdgeWeightedDigraph {

    private static final String NEWLINE = System.getProperty("line.separator");

    private int E;
    private Map<Integer, ArrayList<DirectedEdge>> adj;
    private Map<Integer, HashSet<Integer>> verticesConnected;
    private Map<Integer, Integer> inDegree;

    public DynamicVertexEdgeWeightedDigraph() {
        this.E = 0;
        adj = new HashMap<>();
        verticesConnected = new HashMap<>();
        inDegree = new HashMap<Integer, Integer>();
    }

    public int V() {
        return adj.keySet().size();
    }

    public int E() {
        return E;
    }

    public void addEdge(DirectedEdge e) {
        int v = e.from();
        int w = e.to();
        if (adj.containsKey(v)) {
            ArrayList<DirectedEdge> list = adj.get(v);
            list.add(e);
            HashSet<Integer> set = verticesConnected.get(v);
            set.add(w);
        }
        else {
            ArrayList<DirectedEdge> list = new ArrayList<>();
            list.add(e);
            adj.put(v, list);
            HashSet<Integer> set = new HashSet<>();
            set.add(w);
            verticesConnected.put(v, set);
        }
        adj.putIfAbsent(w, new ArrayList<>());
        verticesConnected.putIfAbsent(w, new HashSet<>());
        if (inDegree.containsKey(w)) {
            inDegree.put(w, inDegree.get(w) + 1);
        }
        else {
            inDegree.put(w, 1);
        }
        E++;
    }

    public Iterable<DirectedEdge> adj(int v) {
        return adj.get(v);
    }

    public Set<Integer> connectingVertices(int v) {
        return verticesConnected.get(v);
    }

    public int outdegree(int v) {
        if (adj.containsKey(v)) {
            return adj.get(v).size();
        }
        else {
            return 0;
        }
    }

    public int indegree(int v) {
        if (inDegree.containsKey(v)) {
            return inDegree.get(v);
        }
        else {
            return 0;
        }
    }

    public Iterable<DirectedEdge> edges() {
        List<DirectedEdge> list = new ArrayList<DirectedEdge>();
        for (Map.Entry<Integer, ArrayList<DirectedEdge>> entry: adj.entrySet()) {
            ArrayList<DirectedEdge> edges = entry.getValue();
            for (DirectedEdge e : edges) {
                list.add(e);
            }
        }
        return list;
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(V() + " " + E + NEWLINE);
        for (Map.Entry<Integer, ArrayList<DirectedEdge>> entry: adj.entrySet()) {
            s.append(entry.getKey() + ": ");
            for (DirectedEdge e : entry.getValue()) {
                s.append(e + "  ");
            }
            s.append(NEWLINE);
        }
        return s.toString();
    }
}
