package com.Ass2D;

public class Program10 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        int search = 9;
        boolean found = false;
        for (int[] row : numbers) {
            for (int num : row) {
                if (num == search)
                    found = true;
            }
        }
        if (found)
            System.out.println(search + " found in 2D array.");
        else
            System.out.println(search + " not found in 2D array.");
    }
}

