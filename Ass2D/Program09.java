package com.Ass2D;

public class Program09 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        int skip = 22;
        System.out.println("2D array after skipping " + skip + ":");
        for (int[] row : numbers) {
            for (int num : row) {
                if (num == skip)
                    continue;
                System.out.println(num);
            }
        }
    }
}

