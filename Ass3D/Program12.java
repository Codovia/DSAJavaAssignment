package com.Ass3D;

//Program: Find size of 3D array without using .length
public class Program12 {
 public static void main(String[] args) {
     int[][][] cube = {
    		 { {10, 15, 22}, {7, 9, 18} },
             { {25, 30, 11}, {13, 6, 5} }
     };

     int totalCount = 0;

     // manually count all elements
     for (int[][] twoD : cube) {
         for (int[] oneD : twoD) {
             for (int num : oneD) {
                 totalCount++;
             }
         }
     }

     System.out.println("---- MULTIDIMENSIONAL (3D) ARRAY SIZE ----");
     System.out.println("Array elements:");
     for (int[][] twoD : cube) {
         for (int[] oneD : twoD) {
             for (int num : oneD) {
                 System.out.print(num + " ");
             }
         }
     }
     System.out.println("\nTotal number of elements (without using .length): " + totalCount);
 }
}

