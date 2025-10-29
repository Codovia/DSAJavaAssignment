package com.Ass2D;

public class Program04 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        System.out.println("Even numbers in 2D array:");
        for (int[] row : numbers) {
            for (int num : row) {
                if (num % 2 == 0)
                    System.out.println(num);
            }
        }
    }
}

