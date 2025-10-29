package com.Ass3D;

public class Program11 {
    public static void main(String[] args) {
        int[][][] numbers = {
            { {10, 15, 22}, {7, 9, 18} },
            { {25, 30, 11}, {13, 6, 5} }
        };

        System.out.println("Prime numbers in 3D array:");
        for (int[][] arr2D : numbers) {
            for (int[] arr1D : arr2D) {
                for (int num : arr1D) {
                    if (isPrime(num))
                        System.out.println(num);
                }
            }
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++)
            if (n % i == 0)
                return false;
        return true;
    }
}

