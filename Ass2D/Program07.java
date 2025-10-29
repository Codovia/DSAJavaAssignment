package com.Ass2D;

public class Program07 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        int sum = 0;
        for (int[] row : numbers) {
            for (int num : row) {
                sum += num;
            }
        }
        System.out.println("Sum of all elements: " + sum);
    }
}

