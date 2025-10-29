package com.Ass1D;

public class Program5 {
 public static void main(String[] args) {
     int[] numbers = {10, 15, 22, 7, 9, 18};
     System.out.println("Odd numbers in the array:");
     for (int num : numbers) {
         if (num % 2 != 0)
             System.out.println(num);
     }
 }
}

