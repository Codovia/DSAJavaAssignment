package com.Ass2D;

public class Program12 {
 public static void main(String[] args) {
     int[][] matrix = {
    		 {10, 15, 22}, {7, 9, 18}
     };

     int totalCount = 0;

     for (int[] row : matrix) {
         for (int num : row) {
             totalCount++;
         }
     }

     System.out.println("---- 2D ARRAY SIZE ----");
     System.out.println("Array elements:");
     for (int[] row : matrix) {
         for (int num : row) {
             System.out.print(num + " ");
         }
     }
     System.out.println("\nTotal number of elements (without using .length): " + totalCount);
 }
}




