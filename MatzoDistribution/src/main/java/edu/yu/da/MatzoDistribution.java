package edu.yu.da;

import java.util.*;

public class MatzoDistribution extends MatzoDistributionBase {

    int V = 0;
    HashMap<String, Integer> intakeVertices;
    HashMap<String, Integer> outtakeVertices;
    List<FlowEdge> edges;
    FlowNetwork network;
    String sourceWarehouse;
    String destinationWarehouse;

    public MatzoDistribution(String sourceWarehouse, int sourceConstraint, String destinationWarehouse) {
        super(sourceWarehouse, sourceConstraint, destinationWarehouse);
        if (sourceWarehouse == null || destinationWarehouse == null || sourceWarehouse.equals("") || destinationWarehouse.equals("")) throw new IllegalArgumentException("Source/Destination warehouses cannot be null/empty");
        if (sourceWarehouse.equals(destinationWarehouse)) throw new IllegalArgumentException("Source and destination warehouses cannot be the same");
        if (sourceConstraint <= 0) throw new IllegalArgumentException("Constraint must be greater than 0");
        this.intakeVertices = new HashMap<>();
        this.outtakeVertices = new HashMap<>();
        this.edges = new ArrayList<>();
        this.network = new FlowNetwork();
        this.sourceWarehouse = sourceWarehouse;
        this.destinationWarehouse = destinationWarehouse;

        //Add source and destination warehouse to the group
        addWarehouse(sourceWarehouse, sourceConstraint);
        addWarehouse(destinationWarehouse, Integer.MAX_VALUE);
    }

    @Override
    public void addWarehouse(String warehouseId, int constraint) {
        if (warehouseId == null || warehouseId.equals("")) throw new IllegalArgumentException("WarehouseID cannot be null or empty");
        if (this.intakeVertices.containsKey(warehouseId) || this.outtakeVertices.containsKey(warehouseId)) throw new IllegalArgumentException("Warehouse with same ID was already added");
        if (constraint <= 0) throw new IllegalArgumentException("Constraint must be greater than 0");

        int intakeVertex = V++;
        int outtakeVertex = V++;
        this.intakeVertices.put(warehouseId, intakeVertex);
        this.outtakeVertices.put(warehouseId, outtakeVertex);

        //Add a network edge between intake vertex and the outtake vertex
        this.network.addEdge(new FlowEdge(intakeVertex, outtakeVertex, constraint));
    }

    @Override
    public void roadExists(String w1, String w2, int constraint) {
        if (w1 == null || w2 == null || w1.equals("") || w2.equals("")) throw new IllegalArgumentException("Source/Destination warehouses cannot be null/empty");
        if (w1.equals(w2)) throw new IllegalArgumentException("Source and destination warehouses cannot be the same");
        if (constraint <= 0) throw new IllegalArgumentException("Constraint must be greater than 0");
        if (!this.intakeVertices.containsKey(w1) && !this.outtakeVertices.containsKey(w1)) throw new IllegalArgumentException("w1 must have been added to the network already");
        if (!this.intakeVertices.containsKey(w2) && !this.outtakeVertices.containsKey(w2)) throw new IllegalArgumentException("w2 must have been added to the network already");

        //If w1 is the sink, throw an exception
        if (w1.equals(this.destinationWarehouse)) throw new IllegalArgumentException("Cannot have road from the destination warehouse");
        //If w2 is the source, throw an exception
        if (w2.equals(this.sourceWarehouse)) throw new IllegalArgumentException("Cannot have road to the source warehouse");

        //Check if there already exists an edge between these two vertices
        //First check if there's an edge from w1 to w2 already
        if (this.network.adj(this.outtakeVertices.get(w1)) != null) {
            for (FlowEdge e: this.network.adj(this.outtakeVertices.get(w1))) {
                if (e.to() == this.intakeVertices.get(w2)) {
                    throw new IllegalArgumentException("There already exists an road between these two warehouses");
                }
            }
        }
        //Then check if there's an edge from w2 to w1 already
        if (this.network.adj(this.outtakeVertices.get(w2)) != null) {
            for (FlowEdge e: this.network.adj(this.outtakeVertices.get(w2))) {
                if (e.to() == this.intakeVertices.get(w1)) {
                    throw new IllegalArgumentException("There already exists an road between these two warehouses");
                }
            }
        }

        //Add the network edge
        this.network.addEdge(new FlowEdge(this.outtakeVertices.get(w1), this.intakeVertices.get(w2), constraint));
    }

    @Override
    public int max() {
        FordFulkerson ff = new FordFulkerson(this.network, 0, 3);
        return ff.value();
    }
}
