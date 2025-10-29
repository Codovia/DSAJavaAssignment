package com.Ass2D;

public class Program06 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        int evenCount = 0, oddCount = 0;
        for (int[] row : numbers) {
            for (int num : row) {
                if (num % 2 == 0)
                    evenCount++;
                else
                    oddCount++;
            }
        }
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }
}

