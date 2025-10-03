package com.example;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CalculatorTest {
    private final Calculator calc = new Calculator();

    @BeforeClass
    public void setUp() {
        var  calc = new Calculator();
    }

    @Test
    public void testAddition() {
        int result =calc.add(5, 3);
        Assert.assertEquals(result, 8, "Addition test failed!");
    }

    @Test
    public void testAdditionWithNegativeNumbers() {
        int result = calc.add(-5, -3);
        Assert.assertEquals(result, -8, "Addition with negative numbers failed!");
    }

    @Test
    public void testMultiplication() {
        int result = calc.multiply(4, 2);
        Assert.assertEquals(result, 8, "Multiplication test failed!");
    }

    @Test
    public void testMultiplicationWithZero() {
        int result = calc.multiply(5, 0);
        Assert.assertEquals(result, 0, "Multiplication with zero failed!");
    }

    @Test
    public void testMultiplicationWithNegativeNumbers() {
        int result = calc.multiply(-4, 3);
        Assert.assertEquals(result, -12, "Multiplication with negatives failed!");
    }
}

