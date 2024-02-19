package edu.yu.da;

import java.awt.*;
import java.util.*;

public class WaterPressure extends WaterPressureBase{

    int V;
    Map<String, Integer> vertices;
    int numberOfEdges;
    String initialInputPump;
    String secondInputPump;
    boolean alreadyAskedForMinAmount;
    double minAmount;
    DynamicVertexEdgeWeightedDigraph graph;
    LazyPrimMST prim;

    public WaterPressure(String initialInputPump) {
        super(initialInputPump);
        if (initialInputPump == null || initialInputPump.length() < 1) {
            throw new IllegalArgumentException("Initial Input Pump Length Cannot Be Less Than One");
        }
        this.graph = new DynamicVertexEdgeWeightedDigraph();
        this.vertices = new HashMap<>();
        this.initialInputPump = initialInputPump;
        this.secondInputPump = null;
        this.minAmount = -1.0;
        this.prim = new LazyPrimMST();
        this.numberOfEdges = 0;
    }

    @Override
    public void addSecondInputPump(String secondInputPump) {
        if (secondInputPump == null || secondInputPump.length() < 1) {
            throw new IllegalArgumentException("Second Input Pump Length Cannot Be Less Than One");
        }
        if (!this.vertices.containsKey(secondInputPump)) {
            throw new IllegalArgumentException("Second Input Pump Must Already be Contained in the Graph");
        }
        if (secondInputPump.equals(this.initialInputPump)) {
            throw new IllegalArgumentException("Second Input Pump Must Be Different From Original Input Pump");
        }
        this.secondInputPump = secondInputPump;
        int indexOfSecondPump = this.vertices.get(secondInputPump);
        prim.setSecondVertex(indexOfSecondPump);
    }

    @Override
    public void addBlockage(String v, String w, double blockage) {
        if (w == null || v == null || v.length() < 1 || w.length() < 1) {
            throw new IllegalArgumentException("Can't add String vertex with length less than one");
        }
        if (v.equals(w)) {
            throw new IllegalArgumentException("Can't add an edge to the same vertex");
        }
        if (blockage <= 0) {
            throw new IllegalArgumentException("Can't add a negative blockage");
        }
        if (this.alreadyAskedForMinAmount) {
            throw new IllegalStateException("minAmount() has already been invoked");
        }

        int vertexV;
        int vertexW;

        Point p = getVW(v, w, blockage);

        vertexV = p.x;
        vertexW = p.y;

        //If edge was already added between the two vertices, throw an exception
        if (graph.connectingVertices(vertexV) != null && graph.connectingVertices(vertexV).contains(vertexW)) {
            throw new IllegalArgumentException("There already exists an edge between these two vertices");
        }

        DirectedEdge e = new DirectedEdge(vertexV, vertexW, blockage);
        graph.addEdge(e);
        this.numberOfEdges++;

    }

    private Point getVW(String v, String w, double blockage) {
        Point p = new Point();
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

        p.x = vertexV;
        p.y = vertexW;
        return p;
    }

    @Override
    public double minAmount() {
        this.alreadyAskedForMinAmount = true;
        if (this.numberOfEdges == 0) {
            return 0;
        }
        if (!this.vertices.containsKey(this.initialInputPump) && !this.vertices.containsKey(secondInputPump)) {
            return -1;
        }
        this.prim.setGraph(this.graph);
        if (this.vertices.containsKey(this.initialInputPump)) {
            int indexOfFirstPump = this.vertices.get(this.initialInputPump);
            prim.setInitialVertex(indexOfFirstPump);
        }
        prim.runPrim();
        if (prim.completeTree()) {
            return prim.getMaxWeight();
        }
        return -1.0;
    }
}
