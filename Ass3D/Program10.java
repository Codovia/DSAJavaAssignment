package com.Ass3D;

public class Program10 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        int search = 11;
        boolean found = false;

        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (num == search)
                        found = true;
                }
            }
        }

        if (found)
            System.out.println(search + " found in 3D array.");
        else
            System.out.println(search + " not found in 3D array.");
    }
}

