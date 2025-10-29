package com.Ass2D;

public class Program05 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        System.out.println("Odd numbers in 2D array:");
        for (int[] row : numbers) {
            for (int num : row) {
                if (num % 2 != 0)
                    System.out.println(num);
            }
        }
    }
}

