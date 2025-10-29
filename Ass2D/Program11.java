package com.Ass2D;

public class Program11 {
    public static void main(String[] args) {
        int[][] numbers = {{10, 15, 22}, {7, 9, 18}};
        System.out.println("Prime numbers in 2D array:");
        for (int[] row : numbers) {
            for (int num : row) {
                if (isPrime(num))
                    System.out.println(num);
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

