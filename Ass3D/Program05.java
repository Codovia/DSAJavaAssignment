package com.Ass3D;

public class Program05 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        System.out.println("Odd numbers in 3D array:");
        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (num % 2 != 0)
                        System.out.println(num);
                }
            }
        }
    }
}

