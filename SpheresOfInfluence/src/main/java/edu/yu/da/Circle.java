package edu.yu.da;

public class Circle implements Comparable<Circle> {

    String id;
    int xValue;
    int radius;
    double geometryNumber;
    double leftIntercept;
    double rightIntercept;

    public Circle (String id, int xValue, int radius, double geometryNumber) {
        this.id = id;
        this.xValue = xValue;
        this.radius = radius;
        this.geometryNumber = geometryNumber;
        double sqrt = Math.sqrt((radius * radius) - geometryNumber);
        this.leftIntercept = -sqrt + xValue;
        this.rightIntercept = sqrt + xValue;

    }

    public double leftIntercept() {
        return this.leftIntercept;
    }

    public double rightIntercept() {
        return this.rightIntercept;
    }

    @Override
    public int compareTo(Circle o) {
        return Double.compare(this.leftIntercept, o.leftIntercept);
    }
}
