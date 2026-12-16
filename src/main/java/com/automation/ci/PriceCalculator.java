package com.automation.ci;

import java.util.List;

public class PriceCalculator {

    public double cartTotal(List<Double> prices) {
        if (prices == null) {
            throw new IllegalArgumentException("prices must not be null");
        }
        double sum = 0;
        for (double price : prices) {
            if (price < 0) {
                throw new IllegalArgumentException("price must not be negative: " + price);
            }
            sum += price;
        }
        return Math.round(sum * 100.0) / 100.0;
    }

    public double applyDiscount(double total, int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("percent must be between 0 and 100: " + percent);
        }
        return Math.round(total * (100 - percent)) / 100.0;
    }
}
