package edu.yu.da;

import java.util.Map;

public class WaterPressure extends WaterPressureBase{

    Map<String, Integer> vertices;
    Map<Integer, String> verticesReversed;
    EdgeWeightedGraph graph;
    String startPump;
    boolean theDeedHasBeenDone;
    double minAmount;

    public WaterPressure(String initialInputPump) {
        super(initialInputPump);
        if (initialInputPump == null || initialInputPump.length() < 1) {
            throw new IllegalArgumentException("Initial Input Pump Length Cannot Be Less Than One");
        }

    }

    @Override
    public void addSecondInputPump(String secondInputPump) {

    }

    @Override
    public void addBlockage(String v, String w, double blockage) {

    }

    @Override
    public double minAmount() {
        return 0;
    }
}