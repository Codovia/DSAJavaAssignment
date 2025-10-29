package com.Ass1D;

//Program: Find size of 1D array without using .length
public class Program12 {
 public static void main(String[] args) {
     int[] numbers = {10, 15, 22, 7, 9, 18};

     int count = 0; // counter to count elements

     // manually count elements
     for (int num : numbers) {
         count++;
     }

     System.out.println("---- 1D ARRAY SIZE ----");
     System.out.println("Array elements:");
     for (int num : numbers) {
         System.out.print(num + " ");
     }
     System.out.println("\nTotal number of elements (without using .length): " + count);
 }
}

