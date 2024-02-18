package edu.yu.da;

import java.awt.*;
import java.util.*;

public class OldWaterPressure extends WaterPressureBase{
    int V;
    Map<Integer, Set<Integer>> allEdges;
    Map<Integer, Integer> edgeTo;
    public Map<Integer, Double> distTo;
    Map<String, Integer> vertices;
    String initialInputPump;
    String secondInputPump;
    boolean alreadyAskedForMinAmount;
    double minAmount;

    public OldWaterPressure(String initialInputPump) {
        super(initialInputPump);
        if (initialInputPump == null || initialInputPump.length() < 1) {
            throw new IllegalArgumentException("Initial Input Pump Length Cannot Be Less Than One");
        }
        this.allEdges = new HashMap<>();
        this.edgeTo = new HashMap<>();
        this.distTo = new HashMap<>();
        this.vertices = new HashMap<>();
        this.initialInputPump = initialInputPump;
        this.secondInputPump = null;
        this.minAmount = -1.0;
    }

    @Override
    public void addSecondInputPump(String secondInputPump) {
        if (secondInputPump == null || secondInputPump.length() < 1) {
            throw new IllegalArgumentException("Second Input Pump Length Cannot Be Less Than One");
        }
        if (!this.vertices.containsKey(secondInputPump)) {
            throw new IllegalArgumentException("Second Input Pump Must Already be Contained in the Graph");
        }
        int indexOfSecondPump = this.vertices.get(secondInputPump);
        //Update W vertex if it was contained in the graph
        this.distTo.put(indexOfSecondPump, 0.0);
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
        if (this.allEdges.containsKey(vertexW) && this.allEdges.get(vertexW).contains(vertexV)) {
            throw new IllegalArgumentException("There already exists an edge between these two vertices");
        }
        if (this.allEdges.containsKey(vertexV) && this.allEdges.get(vertexV).contains(vertexW)) {
            throw new IllegalArgumentException("There already exists an edge between these two vertices");
        }

        //Add edge
        Set<Integer> set;
        if (!this.allEdges.containsKey(vertexW)) {
            set = new HashSet<>();
        } else {
            set = this.allEdges.get(vertexW);
        }
        set.add(vertexV);
        this.allEdges.put(vertexW, set);

        //Update W vertex if it was contained in the graph
        if (this.distTo.get(vertexW) > blockage) {
            this.distTo.put(vertexW, blockage);
            this.edgeTo.put(vertexW, vertexV);
        }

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
            //Keep track of distance
            this.distTo.put(vertexW, blockage);
            this.edgeTo.put(vertexW, vertexV);
        } else {
            vertexW = this.vertices.get(w);
        }

        p.x = vertexV;
        p.y = vertexW;
        return p;
    }

    @Override
    public double minAmount() {
        if (!this.vertices.containsKey(this.initialInputPump)) {
            throw new IllegalStateException("Initial Pump not contained in graph");
        }
        else {
            this.distTo.put(this.vertices.get(this.initialInputPump), 0.0);
        }
        this.alreadyAskedForMinAmount = true;
        this.minAmount = -1.0;
        if (this.distTo.size() != this.V) {
            return this.minAmount;
        }
        for (Double d: this.distTo.values()) {
            if (d > this.minAmount) {
                this.minAmount = d;
            }
        }
        return this.minAmount;
    }
}