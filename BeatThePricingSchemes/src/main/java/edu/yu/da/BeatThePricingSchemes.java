package edu.yu.da;

import java.util.*;

public class BeatThePricingSchemes extends BeatThePricingSchemesBase {

    HashMap<Integer, Double> schemes;
    List<Integer>[] memoization;

    public BeatThePricingSchemes(double unitPrice) {
        super(unitPrice);
        if (unitPrice <= 0) throw new IllegalArgumentException("Unit price must exceed 0");
        this.schemes = new HashMap<>();
        this.schemes.put(1, unitPrice);

        this.memoization = new ArrayList[100];
    }

    @Override
    public void addPricingScheme(double price, int quantity) {
        if (this.schemes.size() == 20) throw new IllegalArgumentException("Cannot add more than 20 schemes");
        if (price <= 0) throw new IllegalArgumentException("Unit price must exceed 0");
        if (quantity <= 0 || quantity > 100) throw new IllegalArgumentException("Quantity must be between 1 and 100");
        this.schemes.put(quantity, price);
    }

    @Override
    public double cheapestPrice(int threshold) {
        if (threshold <= 0 || threshold > 100) throw new IllegalArgumentException("Threshold must be between 1 and 100");
        return 0;
    }

    @Override
    public List<Integer> optimalDecisions() {
        return null;
    }

    public List<Integer> howToSum(int sum) {
        if (sum < 0) return null;
        if (this.memoization[sum] != null) return this.memoization[sum];
        if (sum == 0) return new ArrayList<>();

        for (Integer i: this.schemes.keySet()) {
            int remainder = sum - i;
            List<Integer> result = howToSum(remainder);
            if (result != null) {
                result.add(i);
                this.memoization[sum] = result;
                return result;
            }
        }

        return null;
    }

}
