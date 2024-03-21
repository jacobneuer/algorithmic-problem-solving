package edu.yu.da;

public class Circle implements Comparable<Circle> {

    String id;
    int xValue;
    int radius;
    int maxStrength;
    double leftIntercept;
    double rightIntercept;

    public Circle (String id, int xValue, int radius, int maxStrength) {
        this.id = id;
        this.xValue = xValue;
        this.radius = radius;
        this.maxStrength = maxStrength;
        this.leftIntercept = -Math.sqrt((radius*radius) - (maxStrength - ((double) maxStrength/2))) + xValue;
        this.rightIntercept = Math.sqrt((radius*radius) - (maxStrength - ((double) maxStrength/2))) + xValue;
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
