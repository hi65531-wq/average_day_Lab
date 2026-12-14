package org.example;
import java.util.Arrays;

public class NumberCalculator {

    public int maxLoop(int[] nums) {
        int max = nums[0];

        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }

        return max;
    }

    public int minLoop(int[] nums) {
        int min = nums[0];

        for (int num : nums) {
            if (num < min) {
                min = num;
            }
        }

        return min;
    }

    public int sumLoop(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        return sum;
    }

    public int averageLoop(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        return sumLoop(nums) / nums.length;
    }

    public int maxStream(int[] nums) {
        return Arrays.stream(nums).max().orElseThrow();
    }

    public int minStream(int[] nums) {
        return Arrays.stream(nums).min().orElseThrow();
    }

    public int sumStream(int[] nums) {
        return Arrays.stream(nums).sum();
    }

    public int averageStream(int[] nums) {
        return (int) Arrays.stream(nums).average().orElseThrow();
    }

}