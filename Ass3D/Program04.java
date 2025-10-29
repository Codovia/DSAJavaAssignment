package com.Ass3D;

public class Program04 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        System.out.println("Even numbers in 3D array:");
        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (num % 2 == 0)
                        System.out.println(num);
                }
            }
        }
    }
}

