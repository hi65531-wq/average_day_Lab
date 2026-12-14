package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class NumberCalculatorTest {

    NumberCalculator calculator = new NumberCalculator();

    int[] nums = {5, 10, 15, 20, 25};

    @Test
    public void testMaxLoop() {
        assertEquals(25, calculator.maxLoop(nums));
    }

    @Test
    public void testMinLoop() {
        assertEquals(5, calculator.minLoop(nums));
    }

    @Test
    public void testSumLoop() {
        assertEquals(75, calculator.sumLoop(nums));
    }

    @Test
    public void testAverageLoop() {
        assertEquals(15, calculator.averageLoop(nums));
    }

    @Test
    public void testMaxStream() {
        assertEquals(25, calculator.maxStream(nums));
    }

    @Test
    public void testMinStream() {
        assertEquals(5, calculator.minStream(nums));
    }

    @Test
    public void testSumStream() {
        assertEquals(75, calculator.sumStream(nums));
    }

    @Test
    public void testAverageStream() {
        assertEquals(15, calculator.averageStream(nums));
    }

    @Test
    public void testNegativeNumbers() {
        int[] negatives = {-5, -10, -15, -20};

        assertEquals(-5, calculator.maxLoop(negatives));
        assertEquals(-20, calculator.minLoop(negatives));
        assertEquals(-50, calculator.sumLoop(negatives));
        assertEquals(-12, calculator.averageLoop(negatives));

        assertEquals(-5, calculator.maxStream(negatives));
        assertEquals(-20, calculator.minStream(negatives));
        assertEquals(-50, calculator.sumStream(negatives));
        assertEquals(-12, calculator.averageStream(negatives));
    }

    @Test
    public void testSingleNumber() {
        int[] single = {10};

        assertEquals(10, calculator.maxLoop(single));
        assertEquals(10, calculator.minLoop(single));
        assertEquals(10, calculator.sumLoop(single));
        assertEquals(10, calculator.averageLoop(single));

        assertEquals(10, calculator.maxStream(single));
        assertEquals(10, calculator.minStream(single));
        assertEquals(10, calculator.sumStream(single));
        assertEquals(10, calculator.averageStream(single));
    }

    @Test
    public void testEmptyArray() {
        int[] empty = {};

        assertEquals(0, calculator.sumLoop(empty));
        assertEquals(0, calculator.sumStream(empty));

        assertThrows(IllegalArgumentException.class,
            () -> calculator.averageLoop(empty));

        assertThrows(java.util.NoSuchElementException.class,
            () -> calculator.averageStream(empty));

        assertThrows(java.util.NoSuchElementException.class,
            () -> calculator.maxStream(empty));

        assertThrows(java.util.NoSuchElementException.class,
            () -> calculator.minStream(empty));
    }
}