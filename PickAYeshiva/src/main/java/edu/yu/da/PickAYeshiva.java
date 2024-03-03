package edu.yu.da;

import java.util.*;

public class PickAYeshiva extends PickAYeshivaBase {

    HashSet<Yeshiva> finalPoints;
    Yeshiva[] allPoints;
    double largerTotalPoint;
    double[] finalFacultyRatioRatings;
    double[] finalCookingRatings;

    public PickAYeshiva(double[] facultyRatioRankings, double[] cookingRankings) {
        super(facultyRatioRankings, cookingRankings);

        if (facultyRatioRankings == null || cookingRankings == null) {
            throw new IllegalArgumentException("Can't have null arrays");
        }
        if (facultyRatioRankings.length != cookingRankings.length) {
            throw new IllegalArgumentException("Arrays must be the same length");
        }
        if (facultyRatioRankings.length == 0) {
            this.finalCookingRatings = new double[0];
            this.finalFacultyRatioRatings = new double[0];
            return;
        }

        this.finalPoints = new HashSet<>();
        this.allPoints = new Yeshiva[facultyRatioRankings.length];
        int largestFacultyIndex = 0;
        double largestFaculty = 0.0;
        int largestCookingIndex = 0;
        double largestCooking = 0.0;

        for (int i = 0; i < facultyRatioRankings.length; i++) {
            this.allPoints[i] = new Yeshiva(facultyRatioRankings[i], cookingRankings[i]);
            if (facultyRatioRankings[i] >= largestFaculty) {
                if (facultyRatioRankings[i] == largestFaculty && cookingRankings[i] > largestCooking) {
                    largestFaculty = facultyRatioRankings[i];
                    largestFacultyIndex = i;
                }
                else {
                    largestFaculty = facultyRatioRankings[i];
                    largestFacultyIndex = i;
                }
            }
            if (cookingRankings[i] >= largestCooking) {
                if (cookingRankings[i] == largestCooking && facultyRatioRankings[i] > largestFaculty) {
                    largestCooking = cookingRankings[i];
                    largestCookingIndex = i;
                }
                else {
                    largestCooking = cookingRankings[i];
                    largestCookingIndex = i;
                }
            }
        }

        //Add the extremities to the list automatically and store the larger point total
        Yeshiva largestFacultyYeshiva = new Yeshiva(facultyRatioRankings[largestFacultyIndex], cookingRankings[largestFacultyIndex]);
        this.largerTotalPoint = largestFacultyYeshiva.getTotalPoints();
        Yeshiva bestCookingYeshiva = new Yeshiva(facultyRatioRankings[largestCookingIndex], cookingRankings[largestCookingIndex]);
        if (bestCookingYeshiva.getTotalPoints() > this.largerTotalPoint) {
            this.largerTotalPoint = bestCookingYeshiva.getTotalPoints();
        }

        //Don't run the algorithm if one yeshiva has the best faculty and cooking
        if (largestFacultyIndex == largestCookingIndex || largestFacultyYeshiva.cookingRanking == bestCookingYeshiva.cookingRanking) {
            this.finalFacultyRatioRatings = new double[]{largestFacultyYeshiva.facultyRatio};
            this.finalCookingRatings = new double[]{largestFacultyYeshiva.cookingRanking};
        }

        //Find the rest of the Yeshivot via divide and conquer
        else {
            this.finalPoints = getRidOfYeshivot(0, this.allPoints.length - 1);

            //Fill in the faculty-ratio solution
            this.finalFacultyRatioRatings = new double[this.finalPoints.size()];
            int counter = 0;
            for (Yeshiva y: this.finalPoints) {
                this.finalFacultyRatioRatings[counter] = y.facultyRatio;
                counter++;
            }

            //Fill in the cooking rating solution
            this.finalCookingRatings = new double[this.finalPoints.size()];
            counter = 0;
            for (Yeshiva y: this.finalPoints) {
                this.finalCookingRatings[counter] = y.cookingRanking;
                counter++;
            }
        }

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
        return this.finalFacultyRatioRatings;
    }

    @Override
    public double[] getCookingRankings() {
        return this.finalCookingRatings;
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
