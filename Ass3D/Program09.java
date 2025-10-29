package com.Ass3D;

public class Program09 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        int skip = 15;
        System.out.println("3D array after skipping " + skip + ":");
        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (num == skip) continue;
                    System.out.println(num);
                }
            }
        }
    }
}

