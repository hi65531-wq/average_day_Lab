package org.example;

public class App {
    public static void main(String[] args) {

        NumberCalculator calculator = new NumberCalculator();

        int[] nums = {5, 10, 15, 20, 25};

        System.out.println("=== Using For Loops ===");
        System.out.println("Maximum: " + calculator.maxLoop(nums));
        System.out.println("Minimum: " + calculator.minLoop(nums));
        System.out.println("Sum: " + calculator.sumLoop(nums));
        System.out.println("Average: " + calculator.averageLoop(nums));

        System.out.println();

        System.out.println("=== Using Streams ===");
        System.out.println("Maximum: " + calculator.maxStream(nums));
        System.out.println("Minimum: " + calculator.minStream(nums));
        System.out.println("Sum: " + calculator.sumStream(nums));
        System.out.println("Average: " + calculator.averageStream(nums));
    }
}
