package edu.yu.da;

import java.util.*;

public class PickAYeshiva extends PickAYeshivaBase {

    HashSet<Yeshiva> finalPoints;
    Yeshiva[] allPoints;
    double largerTotalPoint;

    public PickAYeshiva(double[] facultyRatioRankings, double[] cookingRankings) {
        super(facultyRatioRankings, cookingRankings);

        this.finalPoints = new HashSet<>();
        this.allPoints = new Yeshiva[facultyRatioRankings.length];
        int largestFacultyIndex = 0;
        double largestFaculty = 0.0;
        int largestCookingIndex = 0;
        double largestCooking = 0.0;

        for (int i = 0; i < facultyRatioRankings.length; i++) {
            this.allPoints[i] = new Yeshiva(facultyRatioRankings[i], cookingRankings[i]);
            if (facultyRatioRankings[i] > largestFaculty) {
                largestFaculty = facultyRatioRankings[i];
                largestFacultyIndex = i;
            }
            if (cookingRankings[i] > largestCooking) {
                largestCooking = cookingRankings[i];
                largestCookingIndex = i;
            }
        }

        //Add the extremities to the list automatically and store the larger point total
        Yeshiva largestFacultyYeshiva = new Yeshiva(facultyRatioRankings[largestFacultyIndex], cookingRankings[largestFacultyIndex]);
        this.finalPoints.add(largestFacultyYeshiva);
        this.largerTotalPoint = largestFacultyYeshiva.getTotalPoints();
        if (largestFacultyIndex != largestCookingIndex) {
            Yeshiva bestCookingYeshiva = new Yeshiva(facultyRatioRankings[largestCookingIndex], cookingRankings[largestCookingIndex]);
            this.finalPoints.add(bestCookingYeshiva);
            if (bestCookingYeshiva.getTotalPoints() > this.largerTotalPoint) {
                this.largerTotalPoint = bestCookingYeshiva.getTotalPoints();
            }
        }

        //Find the rest of the Yeshivot via divide and conquer
        this.finalPoints = getRidOfYeshivot(0, this.allPoints.length - 1);
    }

    public HashSet<Yeshiva> getRidOfYeshivot(int start, int end) {
        if (start == end) {
            if (this.allPoints[start].getTotalPoints() >= this.largerTotalPoint) {
                HashSet<Yeshiva> set = new HashSet<>();
                set.add(this.allPoints[start]);
                return set;
            }
            else {
                return new HashSet<>();
            }
        }

        int mid = (start + end) / 2;

        HashSet<Yeshiva> leftSet = getRidOfYeshivot(start, mid);
        HashSet<Yeshiva> rightSet = getRidOfYeshivot(mid + 1, end);

        HashSet<Yeshiva> validYeshivas = new HashSet<>();

        //Return a whole set if one of the two of them are empty
        if (leftSet.isEmpty()) {
            return rightSet;
        }
        if (rightSet.isEmpty()) {
            return leftSet;
        }
        //Look for definitely non-included Yeshivot
        for (Yeshiva ly: leftSet) {
            for (Yeshiva ry: rightSet) {
                if (ly.facultyRatio == ry.facultyRatio) {
                    if (ly.cookingRanking < ry.cookingRanking) {
                        validYeshivas.add(ry);
                    }
                    else {
                        validYeshivas.add(ly);
                    }
                    continue;
                }
                else if (ly.cookingRanking == ry.cookingRanking) {
                    if (ly.facultyRatio < ry.facultyRatio) {
                        validYeshivas.add(ry);
                    }
                    else {
                        validYeshivas.add(ly);
                    }
                    continue;
                }
                validYeshivas.add(ry);
                validYeshivas.add(ly);
            }
        }

        return validYeshivas;

    }

    @Override
    public double[] getFacultyRatioRankings() {
        double[] facultyRatioRankings = new double[this.finalPoints.size()];
        int counter = 0;
        for (Yeshiva y: this.finalPoints) {
            facultyRatioRankings[counter] = y.facultyRatio;
            counter++;
        }
        return facultyRatioRankings;
    }

    @Override
    public double[] getCookingRankings() {
        double[] cookingRankings = new double[this.finalPoints.size()];
        int counter = 0;
        for (Yeshiva y: this.finalPoints) {
            cookingRankings[counter] = y.cookingRanking;
            counter++;
        }
        return cookingRankings;
    }
}

class Yeshiva {
    double facultyRatio;
    double cookingRanking;

    public Yeshiva(double facultyRatio, double cookingRanking) {
        this.facultyRatio = facultyRatio;
        this.cookingRanking = cookingRanking;
    }

    public double getTotalPoints() {
        return this.facultyRatio + this.cookingRanking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Yeshiva yeshiva = (Yeshiva) o;
        return Double.compare(yeshiva.facultyRatio, facultyRatio) == 0 && Double.compare(yeshiva.cookingRanking, cookingRanking) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(facultyRatio, cookingRanking);
    }
}
