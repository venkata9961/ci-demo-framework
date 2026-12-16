package com.automation.ciTests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.automation.ci.PriceCalculator;

import java.util.List;

public class PriceCalculatorTests {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    public void cartTotalOfAllSauceDemoProducts() {
        List<Double> prices = List.of(29.99, 9.99, 15.99, 49.99, 7.99, 15.99);
        Assert.assertEquals(calculator.cartTotal(prices), 129.94, 0.001);
    }

    @Test
    public void emptyCartTotalIsZero() {
        Assert.assertEquals(calculator.cartTotal(List.of()), 0.0, 0.001);
    }

    @Test
    public void negativePriceIsRejected() {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> calculator.cartTotal(List.of(10.0, -1.0)));
    }

    @Test
    public void nullPriceListIsRejected() {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> calculator.cartTotal(null));
    }

    @DataProvider(name = "discounts")
    public Object[][] discounts() {
        return new Object[][]{
                {100.00, 0, 100.00},
                {100.00, 10, 90.00},
                {50.00, 50, 25.00},
                {59.98, 10, 53.98},
                {80.00, 100, 0.00}
        };
    }

    @Test(dataProvider = "discounts")
    public void discountIsApplied(double total, int percent, double expected) {
        Assert.assertEquals(calculator.applyDiscount(total, percent), expected, 0.001);
    }

    @DataProvider(name = "invalidPercents")
    public Object[][] invalidPercents() {
        return new Object[][]{{-1}, {101}};
    }

    @Test(dataProvider = "invalidPercents")
    public void invalidDiscountPercentIsRejected(int percent) {
        Assert.assertThrows(IllegalArgumentException.class,
                () -> calculator.applyDiscount(100.0, percent));
    }
}
