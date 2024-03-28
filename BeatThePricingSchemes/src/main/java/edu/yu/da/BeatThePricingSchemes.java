package edu.yu.da;

import java.util.*;

public class BeatThePricingSchemes extends BeatThePricingSchemesBase {

    HashMap<Integer, Double> schemes;
    List<Integer>[] memoization;
    List<Integer> cheapestCombination;
    int[] schemeIndexTracker;
    int schemaCounter;

    public BeatThePricingSchemes(double unitPrice) {
        super(unitPrice);
        if (unitPrice <= 0) throw new IllegalArgumentException("Unit price must exceed 0");
        this.schemes = new HashMap<>();
        this.schemes.put(1, unitPrice);

        this.memoization = new ArrayList[101];
        this.cheapestCombination = new ArrayList<>();
        this.schemeIndexTracker = new int[101];
        this.schemeIndexTracker[1] = 0;
        this.schemaCounter = 0;
    }

    @Override
    public void addPricingScheme(double price, int quantity) {
        if (this.schemaCounter == 20) throw new IllegalArgumentException("Cannot add more than 20 schemes");
        if (price <= 0) throw new IllegalArgumentException("Unit price must exceed 0");
        if (quantity <= 0 || quantity > 100) throw new IllegalArgumentException("Quantity must be between 1 and 100");
        this.schemaCounter++;
        //Only keep track of the quantity if it's the cheapest price of its respective quantity
        if (this.schemes.containsKey(quantity) && this.schemes.get(quantity) < price) {
            return;
        }
        this.schemes.put(quantity, price);
        this.schemeIndexTracker[quantity] = this.schemaCounter;
    }

    @Override
    public double cheapestPrice(int threshold) {
        if (threshold <= 0 || threshold > 100) throw new IllegalArgumentException("Threshold must be between 1 and 100");
        this.cheapestCombination = cheapestSum(threshold);
        return getTotalPrice(this.cheapestCombination);
    }

    @Override
    public List<Integer> optimalDecisions() {
        List<Integer> schemeOrder = new ArrayList<>();
        for (Integer i: this.cheapestCombination) {
            schemeOrder.add(this.schemeIndexTracker[i]);
        }
        Collections.sort(schemeOrder);
        return schemeOrder;
    }

    private List<Integer> cheapestSum(int sum) {
        if (sum <= 0) return new ArrayList<>();
        if (this.memoization[sum] != null) return this.memoization[sum];

        List<Integer> optimalSum = null;

        for (Integer i: this.schemes.keySet()) {
            int remainder = sum - i;
            List<Integer> result = cheapestSum(remainder);
            if (result != null) {
                List<Integer> newResult = new ArrayList<>(result);
                newResult.add(i);
                if (optimalSum == null || getTotalPrice(newResult) < getTotalPrice(optimalSum)) {
                    optimalSum = newResult;
               }
            }
        }

        this.memoization[sum] = optimalSum;
        return optimalSum;
    }

    private double getTotalPrice(List<Integer> combination) {
        double totalPrice = 0;
        for (int quantity : combination) {
            totalPrice += this.schemes.get(quantity);
        }
        return totalPrice;
    }

}
