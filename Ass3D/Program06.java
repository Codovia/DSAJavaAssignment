package com.Ass3D;

public class Program06 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        int evenCount = 0, oddCount = 0;
        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (num % 2 == 0) evenCount++;
                    else oddCount++;
                }
            }
        }

        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }
}

