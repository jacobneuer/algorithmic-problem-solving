package edu.yu.da;

import java.util.*;

public class SpheresOfInfluence extends SpheresOfInfluenceBase {

    int maxStrength;
    int maxRight;
    HashSet<String> ids;
    HashSet<String> coordinates;
    List<Circle> circles;
    double geometryNumber;

    public SpheresOfInfluence(int maxStrength, int maxRight) {
        super(maxStrength, maxRight);
        if (maxStrength <= 0 || maxRight <= 0) {
            throw new IllegalArgumentException("maxStrength and maxRight must be greater than 0");
        }
        this.ids = new HashSet<>();
        this.coordinates = new HashSet<>();
        this.maxStrength = maxStrength;
        this.maxRight = maxRight;
        this.circles = new ArrayList<>();
        this.geometryNumber = (maxStrength - ((double) maxStrength/2)) * (maxStrength - ((double) maxStrength/2));
    }

    @Override
    public void addInfluencer(String id, int xValue, int radius) {
        if (id == null || id.equals("")) {
            throw new IllegalArgumentException("ID cannot be null/empty");
        }
        if (xValue < 0) {
            throw new IllegalArgumentException("xValue cannot be smaller than 0");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("radius must be greater than 0");
        }
        if (this.ids.contains(id)) {
            throw new IllegalArgumentException("Identical ID has already been added");
        }
        if (this.coordinates.contains(xValue + "," + radius)) {
            throw new IllegalArgumentException("Identical ID has already been added");
        }
        //Radius does not reach the outside of "box"
        if (radius < (double) this.maxStrength/2) {
            this.ids.add(id);
            this.coordinates.add(xValue + "," + radius);
            return;
        }

        Circle c = new Circle(id, xValue, radius, this.geometryNumber);
        this.circles.add(c);

        //Keep track of this "influencer"
        this.ids.add(id);
        this.coordinates.add(xValue + "," + radius);

    }

    @Override
    public List<String> getMinimalCoverageInfluencers() {
        List<String> solution = new ArrayList<>();
        Collections.sort(this.circles);
        double currentCheckingStop = 0;
        int currentStrongestIndex = -1;
        double currentStrongestRight = -1;
        for (int i = 0; i < this.circles.size(); i++) {
            if (this.circles.get(i).leftIntercept > currentCheckingStop) {
                if (currentStrongestIndex != -1) {
                    solution.add(this.circles.get(currentStrongestIndex).id);
                }
                else {
                    return Collections.EMPTY_LIST;
                }
                currentCheckingStop = this.circles.get(currentStrongestIndex).rightIntercept;
                i = currentStrongestIndex + 1;
                currentStrongestIndex = -1;
            }
            else if (this.circles.get(i).rightIntercept > this.maxRight) {
                solution.add(this.circles.get(i).id);
                Collections.sort(solution);
                return solution;
            }
            else if (this.circles.get(i).rightIntercept > currentStrongestRight) {
                currentStrongestIndex = i;
                currentStrongestRight = this.circles.get(i).rightIntercept;
            }
        }
        return Collections.EMPTY_LIST;
    }
    
}
