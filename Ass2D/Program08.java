package com.Ass2D;

public class Program08 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        int evenSum = 0, oddSum = 0;
        for (int[] row : numbers) {
            for (int num : row) {
                if (num % 2 == 0)
                    evenSum += num;
                else
                    oddSum += num;
            }
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
    }
}

